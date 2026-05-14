package play;

import static java.util.Arrays.asList;
import static play.GameRunner.findUtility;

import random.RandomHandler;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class SimilarityJumpGame {

    public static void startSimilarityGame(List<Integer>[] graph, int[] coloring, int n) {
        List<int[]> configurations = new ArrayList<>();
        while (doPossibleJump(graph, coloring, n, configurations)) {
        }
    }

    public static boolean doPossibleJump(List<Integer>[] graph, int[] coloring, int n, List<int[]> configurations) {
        List<List<Integer>> possibleJumps = getPossibleJumps(graph, coloring, n);
        while (!possibleJumps.isEmpty()) {
            int x = RandomHandler.random.nextInt(possibleJumps.size());
            coloring[possibleJumps.get(x).get(1)] = coloring[possibleJumps.get(x).get(0)];
            coloring[possibleJumps.get(x).get(0)] = 0;
            configurations.add(coloring.clone());
            if (isRepeatedConfig(configurations)) {
                coloring[possibleJumps.get(x).get(0)] = coloring[possibleJumps.get(x).get(1)];
                coloring[possibleJumps.get(x).get(1)] = 0;
                possibleJumps.remove(x);
                continue;
            }
            return true;
        }

        return false;
    }

    private static List<List<Integer>> getPossibleJumps(List<Integer>[] graph, int[] coloring, int n) {
        List<Integer> emptyNodes = getEmptyNodes(coloring, n);
        List<List<Integer>> possibleJumps = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (coloring[i] != 0) {
                double sourceUtility = findUtilitySimilar(graph, n, i, coloring[i], coloring);
                for (int j = 0; j < emptyNodes.size(); j++) {
                    double potentialUtilityAtDestination = findUtilitySimilar(graph, n, emptyNodes.get(j), coloring[i], coloring);
                    if (potentialUtilityAtDestination > sourceUtility) {
                        possibleJumps.add(new ArrayList<>(asList(i, emptyNodes.get(j))));
                    }
                }
            }
        }

        return possibleJumps;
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

    private static double findUtilitySimilar(List<Integer>[] graph, int n, int i, int sourceColor, int[] coloring) {
        int totalNeighbors = 0;
        int sameTypeNeighbors = 0;

        for (int x = 0; x < graph[i].size(); x++) {
            int j = graph[i].get(x);
            if (coloring[j] != 0) {
                totalNeighbors++;
                if (coloring[j] == sourceColor) {
                    sameTypeNeighbors++;
                }
            }
        }

        if (totalNeighbors == 0) {
            return 0;
        }

        return (double) sameTypeNeighbors / totalNeighbors;
    }

    private static boolean isRepeatedConfig(List<int[]> configurations) {
        for (int i = 0; i < configurations.size() - 1; i ++) {
            boolean isSame = true;
            for (int j = 0; j < configurations.get(i).length; j ++) {
                if (!Objects.equals(configurations.get(i)[j], configurations.get(configurations.size() - 1)[j])) {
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

    public static List<Double> findNumOfMonochromaticClusters(List<Integer>[] graph, int[] coloring, int n) {
        int[] visited = new int[n];
        int numOfClusters = 0;
        int totalSize = 0;
        for (int i = 0; i < n; i ++) {
            if (coloring[i] != 0 && visited[i] == 0) {
                int size = dfsForMonochromaticClusters(graph, coloring, n, visited, i);
                totalSize += size;
                numOfClusters ++;
            }
        }

        return new ArrayList<>(asList((double) numOfClusters, (double) totalSize / numOfClusters));
    }

    private static int dfsForMonochromaticClusters(List<Integer>[] graph, int[] coloring, int n, int[] visited, int i) {
        if (coloring[i] == 0 || visited[i] == 1) {
            return 0;
        }

        visited[i] = 1;
        int ans = 1;
        for (int x = 0; x < graph[i].size(); x++) {
            int j = graph[i].get(x);
            if (visited[j] == 0 && coloring[j] != 0 && coloring[j] == coloring[i]) {
                ans += dfsForMonochromaticClusters(graph, coloring, n, visited, j);
            }
        }

        return ans;
    }

    public static List<Double> findNumOfSegregatedClusters(List<Integer>[] graph, int[] coloring, int n) {
        int[] visited = new int[n];
        int numOfClusters = 0;
        int totalSize = 0;
        for (int i = 0; i < n; i ++) {
            if (coloring[i] != 0 && visited[i] == 0) {
                int size = dfsForSegregatedClusters(graph, coloring, n, visited, i);
                totalSize += size;
                if (size != 0) {
                    numOfClusters++;
                }
            }
        }

        if (numOfClusters == 0) {
            return new ArrayList<>(asList(0.0, 0.0));
        }

        return new ArrayList<>(asList((double) numOfClusters, (double) totalSize / numOfClusters));
    }

    private static int dfsForSegregatedClusters(List<Integer>[] graph, int[] coloring, int n, int[] visited, int i) {

        visited[i] = 1;

        if (findUtility(graph, n, i, coloring[i], coloring) != 0) {
            return 0;
        }

        int ans = 1;
        for (int x = 0; x < graph[i].size(); x++) {
            int j = graph[i].get(x);
            if (visited[j] == 0 && coloring[j] == coloring[i]) {
                ans += dfsForSegregatedClusters(graph, coloring, n, visited, j);
            }
        }

        return ans;
    }


    // only applicable for cylinder and torus
    public static int[] getDoICValues(List<Integer>[] graph, int[] coloring, int n) {

        int[] ans = new int[5];
        for (int i = 0; i < n; i ++) {
            int c = 0;
            if (coloring[i] != 0) {
                for (int x = 0; x < graph[i].size(); x++) {
                    int j = graph[i].get(x);
                    if (coloring[j] != 0 && coloring[i] != coloring[j]) {
                        c++;
                    }
                }
                ans[c] += 1;
            }
        }

        return ans;
    }

    // only applicable for cylinder and torus
    public static int[] getDoITValues(List<Integer>[] graph, int[] coloring, int n) {

        int[] ans = new int[5];
        for (int i = 0; i < n; i ++) {
            if (coloring[i] != 0) {
                Set<Integer> s = new HashSet<>();
                for (int x = 0; x < graph[i].size(); x++) {
                    int j = graph[i].get(x);
                    if (coloring[j] != 0 && coloring[i] != coloring[j]) {
                        s.add(coloring[j]);
                    }
                }
                ans[s.size()] += 1;
            }
        }

        return ans;
    }
}
