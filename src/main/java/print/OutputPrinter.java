package print;

import static constants.FileConstants.OUTPUT;
import static constants.FileConstants.RESOURCES_PATH;
import static constants.FileConstants.TIME_STAMP;
import static random.RandomHandler.seed;
import static random.RandomHandler.useSeed;

import constants.FileConstants;
import random.RandomHandler;

import java.io.File;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

public class OutputPrinter {

    public static String numOfNodes;
    public static String numOfEmptyNodes;
    public static String numOfTypes;
    public static String typeOfGraph;
    public static String degreeOfGraph;
    public static String areTypesSymmetric;
    public static String numOfGamesRan;
    public static String isSeedFromUser;
    public static String seedUsed;


    public static void clearOutputDirectories() {
        Arrays.stream(Objects.requireNonNull(new File(RESOURCES_PATH + FileConstants.GRAPHS)
                .listFiles())).forEach(File::delete);
        Arrays.stream(Objects.requireNonNull(new File(RESOURCES_PATH + FileConstants.COLORINGS)
                .listFiles())).forEach(File::delete);
        Arrays.stream(Objects.requireNonNull(new File(RESOURCES_PATH + FileConstants.JUMPS)
                .listFiles())).forEach(File::delete);
    }

    public static void createTimeStampDir() {
        File timeStampDir = new File(RESOURCES_PATH + OUTPUT + "/" + TIME_STAMP);
        timeStampDir.mkdir();
    }

    public static void setParametersForPrinting(String n, String e, String k, String graphType, String degree, String isSymmetric, String t) {
        numOfNodes = n;
        numOfEmptyNodes = e;
        numOfTypes = k;
        switch (graphType) {
            case "1":
                typeOfGraph = "Cylinder Graph";
                degreeOfGraph = String.valueOf(3);
                break;
            case "2":
                typeOfGraph = "Torus";
                degreeOfGraph = String.valueOf(4);
                break;
            case "3":
                typeOfGraph = "Dense Graph";
                degreeOfGraph = degree;
                break;
            case "4":
                typeOfGraph = "Unit-dis Graph";
                degreeOfGraph = "-";
                break;
            default:
                typeOfGraph = "-";
                degreeOfGraph = "-";
        }

        if (isSymmetric.equals("1")) {
            areTypesSymmetric = "Yes";
        } else {
            areTypesSymmetric = "No";
        }

        numOfGamesRan = t;
        isSeedFromUser = String.valueOf(useSeed);
        if (!useSeed) {
            long theSeed;
            try {
                Field field = Random.class.getDeclaredField("seed");
                field.setAccessible(true);
                AtomicLong scrambledSeed = (AtomicLong) field.get(RandomHandler.random);
                theSeed = (scrambledSeed.get() ^ 0x5DEECE66DL);
            } catch (Exception exception) {
                throw new RuntimeException(exception);
            }
            seedUsed = String.valueOf(theSeed);
        } else {
            seedUsed = String.valueOf(seed);
        }
    }
}
