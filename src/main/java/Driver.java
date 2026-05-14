import static play.SimilarityJumpGame.findNumOfMonochromaticClusters;
import static play.SimilarityJumpGame.findNumOfSegregatedClusters;
import static play.SimilarityJumpGame.getDoICValues;
import static play.SimilarityJumpGame.getDoITValues;
import static print.CsvWriter.createCsvFile;
import static print.CsvWriter.createNewResultsFile;
import static print.CsvWriter.writeOutputStatsInNewCsv;
import static print.OutputPrinter.clearOutputDirectories;
import static print.OutputPrinter.createTimeStampDir;
import static print.OutputPrinter.setParametersForPrinting;
import static random.RandomHandler.seed;
import static random.RandomHandler.useSeed;

import assignment.ColorAssigner;
import graph.GraphCreator;
import play.GameRunner;
import play.SimilarityJumpGame;
import random.RandomHandler;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.IntStream;

public class Driver {

    public static void main(String[] args) {
        clearOutputDirectories();
        createTimeStampDir();
        createCsvFile();

        createNewResultsFile();

        System.out.println("Welcome!");

        int types = Integer.parseInt(args[0]);
        int graph = Integer.parseInt(args[1]);

        customGames(types, graph);
    }

    private static void customGames(int types, int graph) {
        int[] l = new int[] {1, 2, 3, 4, 5, 30, 50, 70, 100};
//        int[] l = new int[] {3, 100};
        for (int i = 0; i < l.length; i ++) {
            final int x = l[i];
            Map<String, Object> mp = new ConcurrentHashMap<>();
            mp.put("ircCount", new AtomicInteger(0));
            mp.put("totalJumps", new AtomicInteger(0));
            mp.put("totalJumpsForBest", new AtomicInteger(0));
            mp.put("totalGames", new AtomicInteger(0));
            mp.put("totalGamesForSegClusterSize1", new AtomicInteger(0));
            mp.put("totalGamesForSegClusterSize2", new AtomicInteger(0));
            mp.put("totalGamesForSegClusterSize3", new AtomicInteger(0));
            mp.put("totalGamesForSegClusterSize4", new AtomicInteger(0));
            mp.put("totalGamesForSegClusterSize5", new AtomicInteger(0));
            mp.put("totalGamesForSegClusterSize6", new AtomicInteger(0));
            mp.put("totalInitialColorfulEdges", new AtomicInteger(0));
            mp.put("totalInitialSocialWelfare", new AtomicInteger(0));
            mp.put("totalFinalColorfulEdges", new AtomicInteger(0));
            mp.put("totalFinalSocialWelfare", new AtomicInteger(0));
            mp.put("totalFinalColorfulEdgesForBest", new AtomicInteger(0));
            mp.put("totalFinalSocialWelfareForBest", new AtomicInteger(0));
            mp.put("totalInitialClusters", new AtomicInteger(0));
            mp.put("totalFinalClusters", new AtomicInteger(0));
            mp.put("totalFinalClustersOfBest", new AtomicInteger(0));
            mp.put("totalInitialSegClusters", new AtomicInteger(0));
            mp.put("totalFinalSegClusters", new AtomicInteger(0));
            mp.put("totalFinalSegClustersOfBest", new AtomicInteger(0));

            mp.put("totalAvgInitialSizeOfClusters", new AtomicReference<>(0.0));
            mp.put("totalAvgFinalSizeOfClusters", new AtomicReference<>(0.0));
            mp.put("totalAvgFinalSizeOfClustersOfBest", new AtomicReference<>(0.0));
            mp.put("totalAvgInitialSizeOfSegClusters", new AtomicReference<>(0.0));
            mp.put("totalAvgFinalSizeOfSegClusters", new AtomicReference<>(0.0));
            mp.put("totalAvgFinalSizeOfSegClustersOfBest", new AtomicReference<>(0.0));

            mp.put("simTotalJumps", new AtomicInteger(0));
            mp.put("simTotalJumpsForBest", new AtomicInteger(0));
            mp.put("simTotalInitialColorfulEdges", new AtomicInteger(0));
            mp.put("simTotalInitialSocialWelfare", new AtomicInteger(0));
            mp.put("simTotalFinalColorfulEdges", new AtomicInteger(0));
            mp.put("simTotalFinalSocialWelfare", new AtomicInteger(0));
            mp.put("simTotalFinalColorfulEdgesForBest", new AtomicInteger(0));
            mp.put("simTotalFinalSocialWelfareForBest", new AtomicInteger(0));
            mp.put("simTotalInitialClusters", new AtomicInteger(0));
            mp.put("simTotalFinalClusters", new AtomicInteger(0));
            mp.put("simTotalFinalClustersOfBest", new AtomicInteger(0));
            mp.put("simTotalInitialSegClusters", new AtomicInteger(0));
            mp.put("simTotalFinalSegClusters", new AtomicInteger(0));
            mp.put("simTotalFinalSegClustersOfBest", new AtomicInteger(0));

            mp.put("simTotalAvgInitialSizeOfClusters", new AtomicReference<>(0.0));
            mp.put("simTotalAvgFinalSizeOfClusters", new AtomicReference<>(0.0));
            mp.put("simTotalAvgFinalSizeOfClustersOfBest", new AtomicReference<>(0.0));
            mp.put("simTotalAvgInitialSizeOfSegClusters", new AtomicReference<>(0.0));
            mp.put("simTotalAvgFinalSizeOfSegClusters", new AtomicReference<>(0.0));
            mp.put("simTotalAvgFinalSizeOfSegClustersOfBest", new AtomicReference<>(0.0));

            mp.put("0->1", new AtomicInteger(0));
            mp.put("0->1 Best", new AtomicInteger(0));
            mp.put("0->1 Sim", new AtomicInteger(0));
            mp.put("0->1 SimBest", new AtomicInteger(0));
            mp.put("0->2", new AtomicInteger(0));
            mp.put("0->2 Best", new AtomicInteger(0));
            mp.put("0->2 Sim", new AtomicInteger(0));
            mp.put("0->2 SimBest", new AtomicInteger(0));
            mp.put("0->3", new AtomicInteger(0));
            mp.put("0->3 Best", new AtomicInteger(0));
            mp.put("0->3 Sim", new AtomicInteger(0));
            mp.put("0->3 SimBest", new AtomicInteger(0));
            mp.put("0->4", new AtomicInteger(0));
            mp.put("0->4 Best", new AtomicInteger(0));
            mp.put("0->4 Sim", new AtomicInteger(0));
            mp.put("0->4 SimBest", new AtomicInteger(0));
            mp.put("1->2", new AtomicInteger(0));
            mp.put("1->2 Best", new AtomicInteger(0));
            mp.put("1->2 Sim", new AtomicInteger(0));
            mp.put("1->2 SimBest", new AtomicInteger(0));
            mp.put("1->3", new AtomicInteger(0));
            mp.put("1->3 Best", new AtomicInteger(0));
            mp.put("1->3 Sim", new AtomicInteger(0));
            mp.put("1->3 SimBest", new AtomicInteger(0));
            mp.put("1->4", new AtomicInteger(0));
            mp.put("1->4 Best", new AtomicInteger(0));
            mp.put("1->4 Sim", new AtomicInteger(0));
            mp.put("1->4 SimBest", new AtomicInteger(0));
            mp.put("2->3", new AtomicInteger(0));
            mp.put("2->3 Best", new AtomicInteger(0));
            mp.put("2->3 Sim", new AtomicInteger(0));
            mp.put("2->3 SimBest", new AtomicInteger(0));
            mp.put("2->4", new AtomicInteger(0));
            mp.put("2->4 Best", new AtomicInteger(0));
            mp.put("2->4 Sim", new AtomicInteger(0));
            mp.put("2->4 SimBest", new AtomicInteger(0));
            mp.put("3->4", new AtomicInteger(0));
            mp.put("3->4 Best", new AtomicInteger(0));
            mp.put("3->4 Sim", new AtomicInteger(0));
            mp.put("3->4 SimBest", new AtomicInteger(0));

            mp.put("initialTotalNumOfAgentsIncidentTo0CE", new AtomicInteger(0));
            mp.put("initialTotalNumOfAgentsIncidentTo1CE", new AtomicInteger(0));
            mp.put("initialTotalNumOfAgentsIncidentTo2CE", new AtomicInteger(0));
            mp.put("initialTotalNumOfAgentsIncidentTo3CE", new AtomicInteger(0));
            mp.put("initialTotalNumOfAgentsIncidentTo4CE", new AtomicInteger(0));

            mp.put("initialTotalNumOfAgentsIncidentTo0DiffTypes", new AtomicInteger(0));
            mp.put("initialTotalNumOfAgentsIncidentTo1DiffTypes", new AtomicInteger(0));
            mp.put("initialTotalNumOfAgentsIncidentTo2DiffTypes", new AtomicInteger(0));
            mp.put("initialTotalNumOfAgentsIncidentTo3DiffTypes", new AtomicInteger(0));
            mp.put("initialTotalNumOfAgentsIncidentTo4DiffTypes", new AtomicInteger(0));

            mp.put("simInitialTotalNumOfAgentsIncidentTo0CE", new AtomicInteger(0));
            mp.put("simInitialTotalNumOfAgentsIncidentTo1CE", new AtomicInteger(0));
            mp.put("simInitialTotalNumOfAgentsIncidentTo2CE", new AtomicInteger(0));
            mp.put("simInitialTotalNumOfAgentsIncidentTo3CE", new AtomicInteger(0));
            mp.put("simInitialTotalNumOfAgentsIncidentTo4CE", new AtomicInteger(0));

            mp.put("simInitialTotalNumOfAgentsIncidentTo0DiffTypes", new AtomicInteger(0));
            mp.put("simInitialTotalNumOfAgentsIncidentTo1DiffTypes", new AtomicInteger(0));
            mp.put("simInitialTotalNumOfAgentsIncidentTo2DiffTypes", new AtomicInteger(0));
            mp.put("simInitialTotalNumOfAgentsIncidentTo3DiffTypes", new AtomicInteger(0));
            mp.put("simInitialTotalNumOfAgentsIncidentTo4DiffTypes", new AtomicInteger(0));

            mp.put("finalTotalNumOfAgentsIncidentTo0CE", new AtomicInteger(0));
            mp.put("finalTotalNumOfAgentsIncidentTo1CE", new AtomicInteger(0));
            mp.put("finalTotalNumOfAgentsIncidentTo2CE", new AtomicInteger(0));
            mp.put("finalTotalNumOfAgentsIncidentTo3CE", new AtomicInteger(0));
            mp.put("finalTotalNumOfAgentsIncidentTo4CE", new AtomicInteger(0));

            mp.put("finalTotalNumOfAgentsIncidentTo0DiffTypes", new AtomicInteger(0));
            mp.put("finalTotalNumOfAgentsIncidentTo1DiffTypes", new AtomicInteger(0));
            mp.put("finalTotalNumOfAgentsIncidentTo2DiffTypes", new AtomicInteger(0));
            mp.put("finalTotalNumOfAgentsIncidentTo3DiffTypes", new AtomicInteger(0));
            mp.put("finalTotalNumOfAgentsIncidentTo4DiffTypes", new AtomicInteger(0));

            mp.put("simFinalTotalNumOfAgentsIncidentTo0CE", new AtomicInteger(0));
            mp.put("simFinalTotalNumOfAgentsIncidentTo1CE", new AtomicInteger(0));
            mp.put("simFinalTotalNumOfAgentsIncidentTo2CE", new AtomicInteger(0));
            mp.put("simFinalTotalNumOfAgentsIncidentTo3CE", new AtomicInteger(0));
            mp.put("simFinalTotalNumOfAgentsIncidentTo4CE", new AtomicInteger(0));

            mp.put("simFinalTotalNumOfAgentsIncidentTo0DiffTypes", new AtomicInteger(0));
            mp.put("simFinalTotalNumOfAgentsIncidentTo1DiffTypes", new AtomicInteger(0));
            mp.put("simFinalTotalNumOfAgentsIncidentTo2DiffTypes", new AtomicInteger(0));
            mp.put("simFinalTotalNumOfAgentsIncidentTo3DiffTypes", new AtomicInteger(0));
            mp.put("simFinalTotalNumOfAgentsIncidentTo4DiffTypes", new AtomicInteger(0));

            mp.put("finalTotalNumOfAgentsIncidentTo0CEForBest", new AtomicInteger(0));
            mp.put("finalTotalNumOfAgentsIncidentTo1CEForBest", new AtomicInteger(0));
            mp.put("finalTotalNumOfAgentsIncidentTo2CEForBest", new AtomicInteger(0));
            mp.put("finalTotalNumOfAgentsIncidentTo3CEForBest", new AtomicInteger(0));
            mp.put("finalTotalNumOfAgentsIncidentTo4CEForBest", new AtomicInteger(0));

            mp.put("finalTotalNumOfAgentsIncidentTo0DiffTypesForBest", new AtomicInteger(0));
            mp.put("finalTotalNumOfAgentsIncidentTo1DiffTypesForBest", new AtomicInteger(0));
            mp.put("finalTotalNumOfAgentsIncidentTo2DiffTypesForBest", new AtomicInteger(0));
            mp.put("finalTotalNumOfAgentsIncidentTo3DiffTypesForBest", new AtomicInteger(0));
            mp.put("finalTotalNumOfAgentsIncidentTo4DiffTypesForBest", new AtomicInteger(0));

            mp.put("simFinalTotalNumOfAgentsIncidentTo0CEForBest", new AtomicInteger(0));
            mp.put("simFinalTotalNumOfAgentsIncidentTo1CEForBest", new AtomicInteger(0));
            mp.put("simFinalTotalNumOfAgentsIncidentTo2CEForBest", new AtomicInteger(0));
            mp.put("simFinalTotalNumOfAgentsIncidentTo3CEForBest", new AtomicInteger(0));
            mp.put("simFinalTotalNumOfAgentsIncidentTo4CEForBest", new AtomicInteger(0));

            mp.put("simFinalTotalNumOfAgentsIncidentTo0DiffTypesForBest", new AtomicInteger(0));
            mp.put("simFinalTotalNumOfAgentsIncidentTo1DiffTypesForBest", new AtomicInteger(0));
            mp.put("simFinalTotalNumOfAgentsIncidentTo2DiffTypesForBest", new AtomicInteger(0));
            mp.put("simFinalTotalNumOfAgentsIncidentTo3DiffTypesForBest", new AtomicInteger(0));
            mp.put("simFinalTotalNumOfAgentsIncidentTo4DiffTypesForBest", new AtomicInteger(0));


            for (int j = 0; j < 100; j ++) {
                List<Long> parameters = Arrays.asList(1000L, (long) x, (long) types, (long) graph, 1L, 10L, 0L);
                runGamesUsingParameters(parameters, i, mp);
            }
            writeOutputStatsInNewCsv(i, 1000, x, types, mp);
        }
    }

    private static void runGamesUsingParameters(List<Long> parameters, int idx, Map<String, Object> mp) {

        int n = Math.toIntExact(parameters.get(0));
        int e = Math.toIntExact(parameters.get(1));
        int k = Math.toIntExact(parameters.get(2));
        int graphType = Math.toIntExact(parameters.get(3));
        int i = 4;
        int degree = -1;
        if (graphType == 3) {
            degree = Math.toIntExact(parameters.get(i++));
        }
        int isSymmetricTypes = Math.toIntExact(parameters.get(i++));
        int numOfTimesToRun = Math.toIntExact(parameters.get(i++));
        useSeed = parameters.get(i ++) == 1;
        if (useSeed) {
            seed = parameters.get(i);
            RandomHandler.random = new Random(seed);
        } else {
            RandomHandler.random = new Random();
        }
        setParametersForPrinting(String.valueOf(n), String.valueOf(e), String.valueOf(k),
                String.valueOf(graphType), String.valueOf(degree), String.valueOf(isSymmetricTypes), String.valueOf(numOfTimesToRun));

        List<Integer>[] graph = getGraph(graphType, degree, n);
        int[] coloring = getColoring(isSymmetricTypes, n, e, k);
        int[] coloringDup = coloring.clone();
        Map<String, AtomicInteger> mpRound = new ConcurrentHashMap<>();
        mpRound.put("totalInitialColorfulEdgesOfRound", new AtomicInteger(0));
        mpRound.put("totalInitialSocialWelfareOfRound", new AtomicInteger(0));
        mpRound.put("totalFinalColorfulEdgesOfRound", new AtomicInteger(0));
        mpRound.put("totalFinalSocialWelfareOfRound", new AtomicInteger(0));
        mpRound.put("totalFinalColorfulEdgesForBestOfRound", new AtomicInteger(0));
        mpRound.put("totalFinalSocialWelfareForBestOfRound", new AtomicInteger(0));
        mpRound.put("simTotalInitialColorfulEdgesOfRound", new AtomicInteger(0));
        mpRound.put("simTotalInitialSocialWelfareOfRound", new AtomicInteger(0));
        mpRound.put("simTotalFinalColorfulEdgesOfRound", new AtomicInteger(0));
        mpRound.put("simTotalFinalSocialWelfareOfRound", new AtomicInteger(0));
        mpRound.put("simTotalFinalColorfulEdgesForBestOfRound", new AtomicInteger(0));
        mpRound.put("simTotalFinalSocialWelfareForBestOfRound", new AtomicInteger(0));


        Thread t1 = new Thread(() -> {
            List<Double> clusterDetails = findNumOfMonochromaticClusters(graph, coloring, n);
            int numOfClustersInitially = clusterDetails.get(0).intValue();
            double avgSizeOfCluster = clusterDetails.get(1);
            ((AtomicInteger) mp.get("totalInitialClusters")).updateAndGet(v -> v + numOfClustersInitially * numOfTimesToRun);
            ((AtomicReference<Double>) mp.get("totalAvgInitialSizeOfClusters")).updateAndGet(v -> v + avgSizeOfCluster * numOfTimesToRun);

            List<Double> segClusterDetails = findNumOfSegregatedClusters(graph, coloring, n);
            int numOfSegClustersInitially = segClusterDetails.get(0).intValue();
            double avgSizeOfSegCluster = segClusterDetails.get(1);
            ((AtomicInteger) mp.get("totalInitialSegClusters")).updateAndGet(v -> v + numOfSegClustersInitially * numOfTimesToRun);
            ((AtomicReference<Double>) mp.get("totalAvgInitialSizeOfSegClusters")).updateAndGet(v -> v + avgSizeOfSegCluster * numOfTimesToRun);
            if (!Objects.equals(avgSizeOfSegCluster, 0.0)) {
                ((AtomicInteger) mp.get("totalGamesForSegClusterSize1")).updateAndGet(v -> v + numOfTimesToRun);
            }
            int[] initialDoICValues = getDoICValues(graph, coloring, n);
            int[] initialDoITValues = getDoITValues(graph, coloring, n);

            for (int x = 0; x < 5; x ++) {
                String s1 = "initialTotalNumOfAgentsIncidentTo" + x + "CE";
                String s2 = "initialTotalNumOfAgentsIncidentTo" + x + "DiffTypes";
                int finalX = x;
                ((AtomicInteger) mp.get(s1)).updateAndGet(v -> v + initialDoICValues[finalX] * numOfTimesToRun);
                ((AtomicInteger) mp.get(s2)).updateAndGet(v -> v + initialDoITValues[finalX] * numOfTimesToRun);
            }

            Thread t3 = new Thread(() -> {
                IntStream.range(0, numOfTimesToRun).parallel().forEach(j -> {
                    GameRunner.startGame(graph, coloring.clone(), n, mp, mpRound);
                });
            });

            Thread t4 = new Thread(() -> {
                IntStream.range(0, numOfTimesToRun).parallel().forEach(j -> {
                    GameRunner.startGameThatChoosesBestJump(graph, coloring.clone(), n, mp, mpRound);
                });
            });

            t3.start();
            t4.start();
            try {
                t3.join();
                t4.join();
            } catch (InterruptedException ex) {
                throw new RuntimeException(ex);
            }
        });

        Thread t2 = new Thread(() -> {
            SimilarityJumpGame.startSimilarityGame(graph, coloringDup, n);
            List<Double> clusterDetails = findNumOfMonochromaticClusters(graph, coloringDup, n);
            int numOfClustersInitially = clusterDetails.get(0).intValue();
            double avgSizeOfCluster = clusterDetails.get(1);
            ((AtomicInteger) mp.get("simTotalInitialClusters")).updateAndGet(v -> v + numOfClustersInitially * numOfTimesToRun);
            ((AtomicReference<Double>) mp.get("simTotalAvgInitialSizeOfClusters")).updateAndGet(v -> v + avgSizeOfCluster * numOfTimesToRun);

            List<Double> segClusterDetails = findNumOfSegregatedClusters(graph, coloringDup, n);
            int numOfSegClustersInitially = segClusterDetails.get(0).intValue();
            double avgSizeOfSegCluster = segClusterDetails.get(1);
            ((AtomicInteger) mp.get("simTotalInitialSegClusters")).updateAndGet(v -> v + numOfSegClustersInitially * numOfTimesToRun);
            if (!Objects.equals(avgSizeOfSegCluster, 0.0)) {
                ((AtomicInteger) mp.get("totalGamesForSegClusterSize4")).updateAndGet(v -> v + numOfTimesToRun);
            }
            ((AtomicReference<Double>) mp.get("simTotalAvgInitialSizeOfSegClusters")).updateAndGet(v -> v + avgSizeOfSegCluster * numOfTimesToRun);

            int[] initialDoICValues = getDoICValues(graph, coloringDup, n);
            int[] initialDoITValues = getDoITValues(graph, coloringDup, n);

            for (int x = 0; x < 5; x ++) {
                String s1 = "simInitialTotalNumOfAgentsIncidentTo" + x + "CE";
                String s2 = "simInitialTotalNumOfAgentsIncidentTo" + x + "DiffTypes";
                int finalX = x;
                ((AtomicInteger) mp.get(s1)).updateAndGet(v -> v + initialDoICValues[finalX] * numOfTimesToRun);
                ((AtomicInteger) mp.get(s2)).updateAndGet(v -> v + initialDoITValues[finalX] * numOfTimesToRun);
            }

            Thread t5 = new Thread(() -> {
                IntStream.range(0, numOfTimesToRun).parallel().forEach(j -> {
                    GameRunner.simStartGame(graph, coloringDup.clone(), n, mp, mpRound);
                });
            });

            Thread t6 = new Thread(() -> {
                IntStream.range(0, numOfTimesToRun).parallel().forEach(j -> {
                    GameRunner.simStartGameThatChoosesBestJump(graph, coloringDup.clone(), n, mp, mpRound);
                });
            });

            t5.start();
            t6.start();
            try {
                t5.join();
                t6.join();
            } catch (InterruptedException ex) {
                throw new RuntimeException(ex);
            }
        });

        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException ex) {
            throw new RuntimeException(ex);
        }

        ((AtomicInteger) mp.get("totalInitialColorfulEdges")).updateAndGet(v -> v + mpRound.get("totalInitialColorfulEdgesOfRound").get());
        ((AtomicInteger) mp.get("totalInitialSocialWelfare")).updateAndGet(v -> v + mpRound.get("totalInitialSocialWelfareOfRound").get());
        ((AtomicInteger) mp.get("totalFinalColorfulEdges")).updateAndGet(v -> v + mpRound.get("totalFinalColorfulEdgesOfRound").get());
        ((AtomicInteger) mp.get("totalFinalSocialWelfare")).updateAndGet(v -> v + mpRound.get("totalFinalSocialWelfareOfRound").get());
        ((AtomicInteger) mp.get("totalFinalColorfulEdgesForBest")).updateAndGet(v -> v + mpRound.get("totalFinalColorfulEdgesForBestOfRound").get());
        ((AtomicInteger) mp.get("totalFinalSocialWelfareForBest")).updateAndGet(v -> v + mpRound.get("totalFinalSocialWelfareForBestOfRound").get());
        ((AtomicInteger) mp.get("simTotalInitialColorfulEdges")).updateAndGet(v -> v + mpRound.get("simTotalInitialColorfulEdgesOfRound").get());
        ((AtomicInteger) mp.get("simTotalInitialSocialWelfare")).updateAndGet(v -> v + mpRound.get("simTotalInitialSocialWelfareOfRound").get());
        ((AtomicInteger) mp.get("simTotalFinalColorfulEdges")).updateAndGet(v -> v + mpRound.get("simTotalFinalColorfulEdgesOfRound").get());
        ((AtomicInteger) mp.get("simTotalFinalSocialWelfare")).updateAndGet(v -> v + mpRound.get("simTotalFinalSocialWelfareOfRound").get());
        ((AtomicInteger) mp.get("simTotalFinalColorfulEdgesForBest")).updateAndGet(v -> v + mpRound.get("simTotalFinalColorfulEdgesForBestOfRound").get());
        ((AtomicInteger) mp.get("simTotalFinalSocialWelfareForBest")).updateAndGet(v -> v + mpRound.get("simTotalFinalSocialWelfareForBestOfRound").get());
    }

    private static List<Integer>[] getGraph(int graphType, int degree, int n) {

        List<Integer>[] g;
        switch (graphType) {
            case 1:
                g = GraphCreator.createThreeRegCylinderGraph(n);
                break;
            case 2:
                g = GraphCreator.createFourRegTorus(n);
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + graphType);
        }

        return g;
    }

    private static int[] getColoring(int colorStrategy, int n, int e, int k) {

        int[] coloring = new int[n];
        switch (colorStrategy) {
            case 1:
                coloring = ColorAssigner.assignColorsRandomlyAndSymmetrically(n, n - e, k, e);
                break;
            case 0:
                coloring = ColorAssigner.assignColorsRandomlyAndAsymmetrically(n, n - e, k, e);
                break;
            default:
        }

        return coloring;
    }
}