package assignment;

import random.RandomHandler;

import java.util.HashSet;
import java.util.Set;

public class ColorAssigner {

    // m is for total num of agents, k is for num of colors
    // returns 1d array that represents what color is at each node (0 means that node is empty)
    public static int[] assignColorsRandomlyAndSymmetrically(int n, int m, int k, int numOfEmptyNodes) {
        int[] colors = new int[n];
        int j = 0, c = 1;
        int numOfNodesThatGetOneExtraColor = m % k;
        for (int i = numOfEmptyNodes; i < n; i ++) {
            colors[i] = c;
            j ++;
            if (j == (m / k)) {
                if (numOfNodesThatGetOneExtraColor == 0) {
                    j = 0;
                    c ++;
                }
            } else if (j == (m / k) + 1) {
                if (numOfNodesThatGetOneExtraColor > 0) {
                    j = 0;
                    c ++;
                    numOfNodesThatGetOneExtraColor --;
                }
            }
        }
        int[] initialOrdering = new int[n];
        for (int i = 0; i < n; i ++) {
            initialOrdering[i] = i;
        }
        int[] randomOrdering = new int[n];
        for (int i = 0; i < n; i ++) {
            int r = RandomHandler.random.nextInt(n - i) + i;
            randomOrdering[i] = initialOrdering[r];
            swap(initialOrdering, r, i);
        }
        int[] coloring = new int[n];
        for (int i = 0; i < n; i ++) {
            coloring[randomOrdering[i]] = colors[i];
        }

        return coloring;
    }

    public static int[] assignColorsRandomlyAndAsymmetrically(int n, int m, int k, int numOfEmptyNodes) {
        int[] nodes = new int[n];
        Set<Integer> emptyNodes = new HashSet<>();

        for (int i = 0; i < n; i ++) {
            nodes[i] = i;
        }
        for (int i = 0; i < numOfEmptyNodes; i ++) {
            int r = RandomHandler.random.nextInt(n - i) + i;
            swap(nodes, r, i);
            emptyNodes.add(nodes[i]);
        }
        int[] coloring = new int[n];
        for (int i = 0; i < n; i ++) {
            if (!emptyNodes.contains(i)) {
                coloring[i] = RandomHandler.random.nextInt(k) + 1;
            }
        }

        return coloring;
    }

    private static void swap(int[] initialOrdering, int r, int i) {
        int x = initialOrdering[i];
        initialOrdering[i] = initialOrdering[r];
        initialOrdering[r] = x;
    }
}
