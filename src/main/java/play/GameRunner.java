package play;

import static java.util.Arrays.asList;
import static play.SimilarityJumpGame.findNumOfMonochromaticClusters;
import static play.SimilarityJumpGame.findNumOfSegregatedClusters;
import static play.SimilarityJumpGame.getDoICValues;
import static play.SimilarityJumpGame.getDoITValues;

import random.RandomHandler;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.IntStream;

public class GameRunner {

    public static void startGame(List<Integer>[] graph, int[] coloring, int n, Map<String, Object> mp, Map<String, AtomicInteger> mpRound) {
        ((AtomicInteger) mp.get("totalGames")).getAndIncrement();
        int initialColorfulEdges = findColorfulEdges(graph, coloring, n);
        int initialSocialWelfare = findSocialWelfare(graph, coloring, n);
        int jumpNumber = 0;
        List<List<Integer>> colorConfigurations = new ArrayList<>();
        storeConfig(coloring, colorConfigurations);
        while (true) {
            int[] randomJumpDetails = findRandomJump(graph, coloring, n);
            if (randomJumpDetails[0] == -1) {
                break;
            }
            int randomSource = randomJumpDetails[1];
            int randomDestination = randomJumpDetails[2];
            coloring[randomDestination] = coloring[randomSource];
            coloring[randomSource] = 0;
            jumpNumber ++;
            storeConfig(coloring, colorConfigurations);
            if (isRepeatedConfig(colorConfigurations)) {
                continue;
            }
            int utilityAtSource = randomJumpDetails[3];
            int utilityAttainedAtTarget = randomJumpDetails[4];
            String jumpString = utilityAtSource + "->" + utilityAttainedAtTarget;
            ((AtomicInteger) mp.get(jumpString)).updateAndGet(v -> v + 1);
        }

        ((AtomicInteger) mp.get("totalJumps")).getAndAdd(jumpNumber);
        int finalColorfulEdges = findColorfulEdges(graph, coloring, n);
        int finalSocialWelfare = findSocialWelfare(graph, coloring, n);
        mpRound.get("totalInitialColorfulEdgesOfRound").updateAndGet(v -> v + initialColorfulEdges);
        mpRound.get("totalInitialSocialWelfareOfRound").updateAndGet(v -> v + initialSocialWelfare);
        mpRound.get("totalFinalColorfulEdgesOfRound").updateAndGet(v -> v + finalColorfulEdges);
        mpRound.get("totalFinalSocialWelfareOfRound").updateAndGet(v -> v + finalSocialWelfare);

        List<Double> clusterDetails = findNumOfMonochromaticClusters(graph, coloring, n);
        ((AtomicInteger) mp.get("totalFinalClusters")).updateAndGet(v -> v + clusterDetails.get(0).intValue());
        ((AtomicReference<Double>) mp.get("totalAvgFinalSizeOfClusters")).updateAndGet(v -> v + clusterDetails.get(1));

        List<Double> segClusterDetails = findNumOfSegregatedClusters(graph, coloring, n);
        ((AtomicInteger) mp.get("totalFinalSegClusters")).updateAndGet(v -> v + segClusterDetails.get(0).intValue());
        if (!Objects.equals(segClusterDetails.get(1), 0.0)) {
            ((AtomicInteger) mp.get("totalGamesForSegClusterSize2")).updateAndGet(v -> v + 1);
        }
        ((AtomicReference<Double>) mp.get("totalAvgFinalSizeOfSegClusters")).updateAndGet(v -> v + segClusterDetails.get(1));


        int[] finalDoICValues = getDoICValues(graph, coloring, n);
        int[] finalDoITValues = getDoITValues(graph, coloring, n);

        for (int x = 0; x < 5; x ++) {
            String s1 = "finalTotalNumOfAgentsIncidentTo" + x + "CE";
            String s2 = "finalTotalNumOfAgentsIncidentTo" + x + "DiffTypes";
            int finalX = x;
            ((AtomicInteger) mp.get(s1)).updateAndGet(v -> v + finalDoICValues[finalX]);
            ((AtomicInteger) mp.get(s2)).updateAndGet(v -> v + finalDoITValues[finalX]);
        }
    }

    public static void startGameThatChoosesBestJump(List<Integer>[] graph, int[] coloring, int n, Map<String, Object> mp, Map<String, AtomicInteger> mpRound) {

        int jumpNumber = 0;
        List<List<Integer>> colorConfigurations = new ArrayList<>();
        storeConfig(coloring, colorConfigurations);
        while (true) {
            int[] bestJumpDetails = findBestJump(graph, coloring, n);
            int maxChangeInUtility = bestJumpDetails[0];
            int bestJumpSource = bestJumpDetails[1];
            int bestJumpDestination = bestJumpDetails[2];
            if (maxChangeInUtility == -1) {
                break;
            }
            coloring[bestJumpDestination] = coloring[bestJumpSource];
            coloring[bestJumpSource] = 0;
            jumpNumber ++;
            storeConfig(coloring, colorConfigurations);
            if (isRepeatedConfig(colorConfigurations)) {
                break;
            }
            int utilityAtSource = bestJumpDetails[3];
            int utilityAttainedAtTarget = bestJumpDetails[4];
            String jumpString = utilityAtSource + "->" + utilityAttainedAtTarget + " Best";
            ((AtomicInteger) mp.get(jumpString)).updateAndGet(v -> v + 1);
        }

        ((AtomicInteger) mp.get("totalJumpsForBest")).getAndAdd(jumpNumber);
        int finalColorfulEdges = findColorfulEdges(graph, coloring, n);
        int finalSocialWelfare = findSocialWelfare(graph, coloring, n);
        mpRound.get("totalFinalColorfulEdgesForBestOfRound").updateAndGet(v -> v + finalColorfulEdges);
        mpRound.get("totalFinalSocialWelfareForBestOfRound").updateAndGet(v -> v + finalSocialWelfare);

        List<Double> clusterDetails = findNumOfMonochromaticClusters(graph, coloring, n);
        ((AtomicInteger) mp.get("totalFinalClustersOfBest")).updateAndGet(v -> v + clusterDetails.get(0).intValue());
        ((AtomicReference<Double>) mp.get("totalAvgFinalSizeOfClustersOfBest")).updateAndGet(v -> v + clusterDetails.get(1));

        List<Double> segClusterDetails = findNumOfSegregatedClusters(graph, coloring, n);
        ((AtomicInteger) mp.get("totalFinalSegClustersOfBest")).updateAndGet(v -> v + segClusterDetails.get(0).intValue());
        if (!Objects.equals(segClusterDetails.get(1), 0.0)) {
            ((AtomicInteger) mp.get("totalGamesForSegClusterSize3")).updateAndGet(v -> v + 1);
        }
        ((AtomicReference<Double>) mp.get("totalAvgFinalSizeOfSegClustersOfBest")).updateAndGet(v -> v + segClusterDetails.get(1));

        int[] finalDoICValues = getDoICValues(graph, coloring, n);
        int[] finalDoITValues = getDoITValues(graph, coloring, n);

        for (int x = 0; x < 5; x ++) {
            String s1 = "finalTotalNumOfAgentsIncidentTo" + x + "CEForBest";
            String s2 = "finalTotalNumOfAgentsIncidentTo" + x + "DiffTypesForBest";
            int finalX = x;
            ((AtomicInteger) mp.get(s1)).updateAndGet(v -> v + finalDoICValues[finalX]);
            ((AtomicInteger) mp.get(s2)).updateAndGet(v -> v + finalDoITValues[finalX]);
        }
    }

    public static void simStartGame(List<Integer>[] graph, int[] coloring, int n, Map<String, Object> mp, Map<String, AtomicInteger> mpRound) {
        int initialColorfulEdges = findColorfulEdges(graph, coloring, n);
        int initialSocialWelfare = findSocialWelfare(graph, coloring, n);
        List<List<Integer>> colorConfigurations = new ArrayList<>();
        storeConfig(coloring, colorConfigurations);
        int jumpNumber = 0;
        while (true) {
            int[] randomJumpDetails = findRandomJump(graph, coloring, n);
            if (randomJumpDetails[0] == -1) {
                break;
            }
            int randomSource = randomJumpDetails[1];
            int randomDestination = randomJumpDetails[2];
            coloring[randomDestination] = coloring[randomSource];
            coloring[randomSource] = 0;
            jumpNumber ++;
            storeConfig(coloring, colorConfigurations);
            if (isRepeatedConfig(colorConfigurations)) {
                break;
            }
            int utilityAtSource = randomJumpDetails[3];
            int utilityAttainedAtTarget = randomJumpDetails[4];
            String jumpString = utilityAtSource + "->" + utilityAttainedAtTarget + " Sim";
            ((AtomicInteger) mp.get(jumpString)).updateAndGet(v -> v + 1);
        }

        ((AtomicInteger) mp.get("simTotalJumps")).addAndGet(jumpNumber);
        int finalColorfulEdges = findColorfulEdges(graph, coloring, n);
        int finalSocialWelfare = findSocialWelfare(graph, coloring, n);

        mpRound.get("simTotalInitialColorfulEdgesOfRound").updateAndGet(v -> v + initialColorfulEdges);
        mpRound.get("simTotalInitialSocialWelfareOfRound").updateAndGet(v -> v + initialSocialWelfare);
        mpRound.get("simTotalFinalColorfulEdgesOfRound").updateAndGet(v -> v + finalColorfulEdges);
        mpRound.get("simTotalFinalSocialWelfareOfRound").updateAndGet(v -> v + finalSocialWelfare);

        List<Double> clusterDetails = findNumOfMonochromaticClusters(graph, coloring, n);
        ((AtomicInteger) mp.get("simTotalFinalClusters")).updateAndGet(v -> v + clusterDetails.get(0).intValue());
        ((AtomicReference<Double>) mp.get("simTotalAvgFinalSizeOfClusters")).updateAndGet(v -> v + clusterDetails.get(1));

        List<Double> segClusterDetails = findNumOfSegregatedClusters(graph, coloring, n);
        ((AtomicInteger) mp.get("simTotalFinalSegClusters")).updateAndGet(v -> v + segClusterDetails.get(0).intValue());
        if (!Objects.equals(segClusterDetails.get(1), 0.0)) {
            ((AtomicInteger) mp.get("totalGamesForSegClusterSize5")).updateAndGet(v -> v + 1);
        }
        ((AtomicReference<Double>) mp.get("simTotalAvgFinalSizeOfSegClusters")).updateAndGet(v -> v + segClusterDetails.get(1));

        int[] finalDoICValues = getDoICValues(graph, coloring, n);
        int[] finalDoITValues = getDoITValues(graph, coloring, n);

        for (int x = 0; x < 5; x ++) {
            String s1 = "simFinalTotalNumOfAgentsIncidentTo" + x + "CE";
            String s2 = "simFinalTotalNumOfAgentsIncidentTo" + x + "DiffTypes";
            int finalX = x;
            ((AtomicInteger) mp.get(s1)).updateAndGet(v -> v + finalDoICValues[finalX]);
            ((AtomicInteger) mp.get(s2)).updateAndGet(v -> v + finalDoITValues[finalX]);
        }
    }

    public static void simStartGameThatChoosesBestJump(List<Integer>[] graph, int[] coloring, int n, Map<String, Object> mp, Map<String, AtomicInteger> mpRound) {
        List<List<Integer>> colorConfigurations = new ArrayList<>();
        storeConfig(coloring, colorConfigurations);
        int jumpNumber = 0;
        while (true) {
            int[] bestJumpDetails = findBestJump(graph, coloring, n);
            int maxChangeInUtility = bestJumpDetails[0];
            int bestJumpSource = bestJumpDetails[1];
            int bestJumpDestination = bestJumpDetails[2];
            if (maxChangeInUtility == -1) {
                break;
            }
            coloring[bestJumpDestination] = coloring[bestJumpSource];
            coloring[bestJumpSource] = 0;
            jumpNumber ++;
            storeConfig(coloring, colorConfigurations);
            if (isRepeatedConfig(colorConfigurations)) {
                break;
            }
            int utilityAtSource = bestJumpDetails[3];
            int utilityAttainedAtTarget = bestJumpDetails[4];
            String jumpString = utilityAtSource + "->" + utilityAttainedAtTarget + " SimBest";
            ((AtomicInteger) mp.get(jumpString)).updateAndGet(v -> v + 1);
        }

        ((AtomicInteger) mp.get("simTotalJumpsForBest")).addAndGet(jumpNumber);
        int finalColorfulEdges = findColorfulEdges(graph, coloring, n);
        int finalSocialWelfare = findSocialWelfare(graph, coloring, n);
        mpRound.get("simTotalFinalColorfulEdgesForBestOfRound").updateAndGet(v -> v + finalColorfulEdges);
        mpRound.get("simTotalFinalSocialWelfareForBestOfRound").updateAndGet(v -> v + finalSocialWelfare);

        List<Double> clusterDetails = findNumOfMonochromaticClusters(graph, coloring, n);
        ((AtomicInteger) mp.get("simTotalFinalClustersOfBest")).updateAndGet(v -> v + clusterDetails.get(0).intValue());
        ((AtomicReference<Double>) mp.get("simTotalAvgFinalSizeOfClustersOfBest")).updateAndGet(v -> v + clusterDetails.get(1));

        List<Double> segClusterDetails = findNumOfSegregatedClusters(graph, coloring, n);
        ((AtomicInteger) mp.get("simTotalFinalSegClustersOfBest")).updateAndGet(v -> v + segClusterDetails.get(0).intValue());
        if (!Objects.equals(segClusterDetails.get(1), 0.0)) {
            ((AtomicInteger) mp.get("totalGamesForSegClusterSize6")).updateAndGet(v -> v + 1);
        }
        ((AtomicReference<Double>) mp.get("simTotalAvgFinalSizeOfSegClustersOfBest")).updateAndGet(v -> v + segClusterDetails.get(1));

        int[] finalDoICValues = getDoICValues(graph, coloring, n);
        int[] finalDoITValues = getDoITValues(graph, coloring, n);

        for (int x = 0; x < 5; x ++) {
            String s1 = "simFinalTotalNumOfAgentsIncidentTo" + x + "CEForBest";
            String s2 = "simFinalTotalNumOfAgentsIncidentTo" + x + "DiffTypesForBest";
            int finalX = x;
            ((AtomicInteger) mp.get(s1)).updateAndGet(v -> v + finalDoICValues[finalX]);
            ((AtomicInteger) mp.get(s2)).updateAndGet(v -> v + finalDoITValues[finalX]);
        }
    }

    private static void storeConfig(int[] coloring, List<List<Integer>> colorConfigurations) {
        List<Integer> coloringAsList = new ArrayList<>();
        for (int i = 0; i < coloring.length; i ++) {
            coloringAsList.add(coloring[i]);
        }
        colorConfigurations.add(coloringAsList);
    }

    private static int[] findRandomJump(List<Integer>[] graph, int[] coloring, int n) {

        List<List<Integer>> potentialJumps = Collections.synchronizedList(new ArrayList<>());
        List<Integer> emptyNodes = getEmptyNodes(coloring, n);
        IntStream.range(0, n).parallel().forEach(i -> {
            if (coloring[i] != 0) {
                int utilityAtSource = findUtility(graph, n, i, coloring[i], coloring);
                for (int j = 0; j < emptyNodes.size(); j++) {
                    int potentialTarget = emptyNodes.get(j);
                    int utilityAttainedByThisAgentAtTarget = findUtility(graph, n, potentialTarget, coloring[i], coloring);
                    if (utilityAttainedByThisAgentAtTarget > utilityAtSource) {
                        potentialJumps.add(new ArrayList<>(asList(i, potentialTarget, utilityAtSource, utilityAttainedByThisAgentAtTarget)));;
                    }
                }
            }
        });

        if (potentialJumps.isEmpty()) {
            return new int[] {-1, -1, -1, -1, -1};
        }

        int randomIndex = RandomHandler.random.nextInt(potentialJumps.size());
        return new int[] {0, potentialJumps.get(randomIndex).get(0), potentialJumps.get(randomIndex).get(1),
                potentialJumps.get(randomIndex).get(2), potentialJumps.get(randomIndex).get(3)};
    }

    private static int[] findBestJump(List<Integer>[] graph, int[] coloring, int n) {
        AtomicInteger maxChange = new AtomicInteger(0);
        List<List<Integer>> bestJumps = Collections.synchronizedList(new ArrayList<>());
        List<Integer> emptyNodes = getEmptyNodes(coloring, n);
        IntStream.range(0, n).parallel().forEach(i -> {
            if (coloring[i] != 0) {
                int utilityAtSource = findUtility(graph, n, i, coloring[i], coloring);
                for (int j = 0; j < emptyNodes.size(); j++) {
                    int potentialTarget = emptyNodes.get(j);
                    int utilityAttainedByThisAgentAtTarget = findUtility(graph, n, potentialTarget, coloring[i], coloring);
                    if (utilityAttainedByThisAgentAtTarget > utilityAtSource) {
                        if (utilityAttainedByThisAgentAtTarget - utilityAtSource > maxChange.get()) {
                            bestJumps.clear();
                            bestJumps.add(new ArrayList<>(asList(i, potentialTarget, utilityAtSource, utilityAttainedByThisAgentAtTarget)));
                            maxChange.set(utilityAttainedByThisAgentAtTarget - utilityAtSource);
                        } else if (maxChange.get() > 0 && utilityAttainedByThisAgentAtTarget - utilityAtSource == maxChange.get()) {
                            bestJumps.add(new ArrayList<>(asList(i, potentialTarget, utilityAtSource, utilityAttainedByThisAgentAtTarget)));
                        }
                    }
                }
            }
        });

        if (bestJumps.isEmpty()) {
            return new int[] {-1, -1, -1, -1, -1};
        }

        int randomIndex = RandomHandler.random.nextInt(bestJumps.size());
        return new int[] {maxChange.get(), bestJumps.get(randomIndex).get(0), bestJumps.get(randomIndex).get(1),
                bestJumps.get(randomIndex).get(2), bestJumps.get(randomIndex).get(3)};
    }

    private static List<Integer> getEmptyNodes(int[] coloring, int n) {
        List<Integer> emptyNodes = new ArrayList<>();
        for (int i = 0; i < n; i ++) {
            if (coloring[i] == 0) {
                emptyNodes.add(i);
            }
        }

        return emptyNodes;
    }

    public static int findUtility(List<Integer>[] graph, int n, int i, int sourceColor, int[] coloring) {
        Set<Integer> neighborColors = new HashSet<>();
        for (int x = 0; x < graph[i].size(); x++) {
            int j = graph[i].get(x);
            if (coloring[j] != 0 && coloring[j] != sourceColor) {
                neighborColors.add(coloring[j]);
            }
        }

        return neighborColors.size();
    }

    private static boolean isRepeatedConfig(List<List<Integer>> colorConfigurations) {
        List<Integer> lastConfig = colorConfigurations.get(colorConfigurations.size() - 1);
        for (int i = 0; i < colorConfigurations.size() - 1; i ++) {
            boolean isSame = true;
            for (int j = 0; j < colorConfigurations.get(i).size(); j ++) {
                if (!Objects.equals(colorConfigurations.get(i).get(j), lastConfig.get(j))) {
                    isSame = false;
                    break;
                }
            }
            if (isSame) {
                return true;
            }
        }

        return false;
    }

    private static int findColorfulEdges(List<Integer>[] graph, int[] coloring, int n) {
        int numOfColorfulEdges = 0;
        for (int i = 0; i < n; i ++) {
            for (int x = 0; x < graph[i].size(); x++) {
                int j = graph[i].get(x);
                if (coloring[i] != 0 && coloring[j] != 0 && coloring[i] != coloring[j]) {
                    numOfColorfulEdges ++;
                }
            }
        }

        return numOfColorfulEdges / 2;
    }

    private static int findSocialWelfare(List<Integer>[] graph, int[] coloring, int n) {
        int socialWelfare = 0;
        for (int i = 0; i < n; i ++) {
            if (coloring[i] != 0) {
                socialWelfare += findUtility(graph, n, i, coloring[i], coloring);
            }
        }

        return socialWelfare;
    }
}
