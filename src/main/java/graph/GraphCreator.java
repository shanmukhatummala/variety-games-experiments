package graph;

import java.util.ArrayList;
import java.util.List;

public class GraphCreator {

    // n must be even and n must be greater than 2
    public static List<Integer>[] createThreeRegCylinderGraph(int n) {

        int[][] graph = new int[n][n];
        int firstRowEnd = (n - 1) / 2;
        int secondRowBegin = n / 2;
        for (int i = 0; i < firstRowEnd; i ++) {
            graph[i][i + 1] = 1;
            graph[i + 1][i] = 1;
        }
        graph[0][firstRowEnd] = 1;
        graph[firstRowEnd][0] = 1;
        for (int i = secondRowBegin; i < n - 1; i ++) {
            graph[i][i + 1] = 1;
            graph[i + 1][i] = 1;
        }
        graph[secondRowBegin][n - 1] = 1;
        graph[n - 1][secondRowBegin] = 1;

        for (int i = 0; i <= firstRowEnd; i ++) {
            graph[i][i + secondRowBegin] = 1;
            graph[i + secondRowBegin][i] = 1;
        }

        return convertToAdjList(graph, n);
    }

    // n must have 2 factors greater than 2
    public static List<Integer>[] createFourRegTorus(int n) {

        int[][] graph = new int[n][n];
        int numOfNodesPerRow = getNumberOfNodesPerRow(n);
        int numOfNodesPerColumn = n / numOfNodesPerRow;
        int x = 0;
        for (int i = 0; i < numOfNodesPerColumn; i ++) {
            int s = x;
            for (int j = 0; j < numOfNodesPerRow - 1; j ++) {
                graph[x][x + 1] = 1;
                graph[x + 1][x] = 1;
                x ++;
            }
            graph[x][s] = 1;
            graph[s][x] = 1;
            x ++;
        }

        int y = 0;
        for (int i = 0; i < numOfNodesPerRow; i ++) {
            for (int j = 0; j < numOfNodesPerColumn; j ++) {
                graph[y][(y + numOfNodesPerRow) % n] = 1;
                graph[(y + numOfNodesPerRow) % n][y] = 1;
                y ++;
            }
        }

        return convertToAdjList(graph, n);
    }

    private static int getNumberOfNodesPerRow(int n) {
        for (int i = ((int) Math.sqrt(n)); i >= 3; i --) {
            if (n % i == 0) {
                return i;
            }
        }

        System.out.println("Not able to create a 4 reg graph");
        return -1;
    }

    private static List<Integer>[] convertToAdjList(int[][] graph, int n) {
        List<Integer>[] adjList = new List[n];
        for (int i = 0; i < n; i ++) {
            adjList[i] = new ArrayList<>();
        }
        for (int i = 0; i < n; i ++) {
            for (int j = 0; j < n; j ++) {
                if (graph[i][j] == 1) {
                    adjList[i].add(j);
                }
            }
        }

        return adjList;
    }
}
