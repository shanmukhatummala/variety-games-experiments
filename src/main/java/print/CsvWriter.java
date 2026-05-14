package print;

import static constants.FileConstants.OUTPUT;
import static constants.FileConstants.RESOURCES_PATH;
import static constants.FileConstants.TIME_STAMP;
import static java.nio.file.Files.createFile;
import static print.OutputPrinter.areTypesSymmetric;
import static print.OutputPrinter.degreeOfGraph;
import static print.OutputPrinter.isSeedFromUser;
import static print.OutputPrinter.numOfEmptyNodes;
import static print.OutputPrinter.numOfGamesRan;
import static print.OutputPrinter.numOfNodes;
import static print.OutputPrinter.numOfTypes;
import static print.OutputPrinter.seedUsed;
import static print.OutputPrinter.typeOfGraph;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class CsvWriter {
    public static void createCsvFile() {

        String filePath = RESOURCES_PATH + OUTPUT + "/" + TIME_STAMP + "/" + "results.csv";
        try {
            Path csvFilePath = Paths.get(filePath);
            if (!Files.exists(csvFilePath)) {
                createFile(csvFilePath);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(createCsvRow("gameBatchNumber", "numOfNodes", "numOfEmptyNodes",
                    "numOfTypes", "typeOfGraph", "degreeOfGraph", "areTypesSymmetric",
                    "numOfGamesRan", "isSeedFromUser", "seedUsed",
                    "avgInitialColorfulEdges", "avgFinalColorfulEdges", "avgInitialSocialWelfare", "avgFinalSocialWelfare",
                    "finalColorfulEdgesForBestJump", "finalSocialWelfareForBestJump", "simAvgInitialColorfulEdges", "simAvgFinalColorfulEdges",
                    "simAvgInitialSocialWelfare", "simAvgFinalSocialWelfare", "simFinalColorfulEdgesForBestJump", "simFinalSocialWelfareForBestJump"));
        } catch (IOException e) {
            throw new RuntimeException("Error when writing to csv file");
        }
    }

    public static void writeResultsInCsv(int gameBatchNumber, Map<String, AtomicInteger> mpRound, int numOfTimesToRun) {

        String filePath = RESOURCES_PATH + OUTPUT + "/" + TIME_STAMP + "/" + "results.csv";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write(createCsvRow(String.valueOf(gameBatchNumber),
                    numOfNodes, numOfEmptyNodes, numOfTypes, typeOfGraph, degreeOfGraph,
                    areTypesSymmetric, numOfGamesRan, isSeedFromUser, seedUsed,
                    getAvgOfRound("totalInitialColorfulEdgesOfRound", numOfTimesToRun, mpRound),
                    getAvgOfRound("totalFinalColorfulEdgesOfRound", numOfTimesToRun, mpRound),
                    getAvgOfRound("totalInitialSocialWelfareOfRound", numOfTimesToRun, mpRound),
                    getAvgOfRound("totalFinalSocialWelfareOfRound", numOfTimesToRun, mpRound),
                    getAvgOfRound("totalFinalColorfulEdgesForBestOfRound", numOfTimesToRun, mpRound),
                    getAvgOfRound("totalFinalSocialWelfareForBestOfRound", numOfTimesToRun, mpRound),
                    getAvgOfRound("simTotalInitialColorfulEdgesOfRound", numOfTimesToRun, mpRound),
                    getAvgOfRound("simTotalFinalColorfulEdgesOfRound", numOfTimesToRun, mpRound),
                    getAvgOfRound("simTotalInitialSocialWelfareOfRound", numOfTimesToRun, mpRound),
                    getAvgOfRound("simTotalFinalSocialWelfareOfRound", numOfTimesToRun, mpRound),
                    getAvgOfRound("simTotalFinalColorfulEdgesForBestOfRound", numOfTimesToRun, mpRound),
                    getAvgOfRound("simTotalFinalSocialWelfareForBestOfRound", numOfTimesToRun, mpRound)));
        } catch (IOException e) {
            throw new RuntimeException("Error when writing to csv file");
        }
    }

    public static void createNewResultsFile() {
        String filePath = RESOURCES_PATH + OUTPUT + "/" + "newresults.csv";
        try {
            Path csvFilePath = Paths.get(filePath);
            if (!Files.exists(csvFilePath)) {
                createFile(csvFilePath);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false))) {
            StringBuilder firstLine = new StringBuilder("id,n,e,t,avgJumps,numGamesLedToIRC,avgInitialColorfulEdges,avgFinalColorfulEdges,avgInitialSocialWelfare,avgFinalSocialWelfare," +
                    "avgColorfulEdgesForBestJump,avgSocialWelfareForBestJump,simAvgInitialColorfulEdges,simAvgFinalColorfulEdges,simAvgInitialSocialWelfare," +
                    "simAvgFinalSocialWelfare,simAvgColorfulEdgesForBestJump,simAvgSocialWelfareForBestJump,avgJumpsOfBest,simAvgJumps,simAvgJumpsOfBest," +
                    "avgInitialClusters,avgFinalClusters,avgFinalClustersForBest,simAvgInitialClusters,simAvgFinalClusters,simAvgFinalClustersForBest," +
                    "avgInitialSizeOfClusters,avgFinalSizeOfClusters,avgFinalSizeOfClustersOfBest,simAvgInitialSizeOfClusters,simAvgFinalSizeOfClusters," +
                    "simAvgFinalSizeOfClustersOfBest," +
                    "avgInitialSegClusters,avgFinalSegClusters,avgFinalSegClustersForBest,simAvgInitialSegClusters,simAvgFinalSegClusters,simAvgFinalSegClustersForBest," +
                    "avgInitialSizeOfSegClusters,avgFinalSizeOfSegClusters,avgFinalSizeOfSegClustersOfBest,simAvgInitialSizeOfSegClusters,simAvgFinalSizeOfSegClusters," +
                    "simAvgFinalSizeOfSegClustersOfBest," +
                    "0->1,0->1 Best,0->1 Sim,0->1 SimBest,0->2,0->2 Best,0->2 Sim,0->2 SimBest,0->3,0->3 Best,0->3 Sim,0->3 SimBest,0->4,0->4 Best,0->4 Sim,0->4 SimBest," +
                    "1->2,1->2 Best,1->2 Sim,1->2 SimBest,1->3,1->3 Best,1->3 Sim,1->3 SimBest,1->4,1->4 Best,1->4 Sim,1->4 SimBest," +
                    "2->3,2->3 Best,2->3 Sim,2->3 SimBest,2->4,2->4 Best,2->4 Sim,2->4 SimBest," +
                    "3->4,3->4 Best,3->4 Sim,3->4 SimBest,");

            for (int x = 0; x < 5; x ++) {
                firstLine.append("initialTotalNumOfAgentsIncidentTo").append(x).append("CE,");
            }
            for (int x = 0; x < 5; x ++) {
                firstLine.append("initialTotalNumOfAgentsIncidentTo").append(x).append("DiffTypes,");
            }
            for (int x = 0; x < 5; x ++) {
                firstLine.append("simInitialTotalNumOfAgentsIncidentTo").append(x).append("CE,");
            }
            for (int x = 0; x < 5; x ++) {
                firstLine.append("simInitialTotalNumOfAgentsIncidentTo").append(x).append("DiffTypes,");
            }
            for (int x = 0; x < 5; x ++) {
                firstLine.append("finalTotalNumOfAgentsIncidentTo").append(x).append("CE,");
            }
            for (int x = 0; x < 5; x ++) {
                firstLine.append("finalTotalNumOfAgentsIncidentTo").append(x).append("DiffTypes,");
            }
            for (int x = 0; x < 5; x ++) {
                firstLine.append("simFinalTotalNumOfAgentsIncidentTo").append(x).append("CE,");
            }
            for (int x = 0; x < 5; x ++) {
                firstLine.append("simFinalTotalNumOfAgentsIncidentTo").append(x).append("DiffTypes,");
            }
            for (int x = 0; x < 5; x ++) {
                firstLine.append("finalTotalNumOfAgentsIncidentTo").append(x).append("CEForBest,");
            }
            for (int x = 0; x < 5; x ++) {
                firstLine.append("finalTotalNumOfAgentsIncidentTo").append(x).append("DiffTypesForBest,");
            }
            for (int x = 0; x < 5; x ++) {
                firstLine.append("simFinalTotalNumOfAgentsIncidentTo").append(x).append("CEForBest,");
            }
            for (int x = 0; x < 5; x ++) {
                firstLine.append("simFinalTotalNumOfAgentsIncidentTo").append(x).append("DiffTypesForBest,");
            }
            firstLine.deleteCharAt(firstLine.length() - 1);
            firstLine.append("\n");
            writer.write(firstLine.toString());
        } catch (IOException e) {
            throw new RuntimeException("Error when writing to csv file");
        }
    }

    public static void writeOutputStatsInNewCsv(int g, int n, int e, int t, Map<String, Object> mp) {

        String filePath = RESOURCES_PATH + OUTPUT + "/" + "newresults.csv";

        double totalGames = ((AtomicInteger) mp.get("totalGames")).get();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write(createCsvRow(String.valueOf(g), String.valueOf(n), String.valueOf(e), String.valueOf(t),
                    getAvg("totalJumps", totalGames, mp, true),
                    String.valueOf(((AtomicInteger) mp.get("ircCount")).get()),
                    getAvg("totalInitialColorfulEdges", totalGames, mp, true),
                    getAvg("totalFinalColorfulEdges", totalGames, mp, true),
                    getAvg("totalInitialSocialWelfare", totalGames, mp, true),
                    getAvg("totalFinalSocialWelfare", totalGames, mp, true),
                    getAvg("totalFinalColorfulEdgesForBest", totalGames, mp, true),
                    getAvg("totalFinalSocialWelfareForBest", totalGames, mp, true),
                    getAvg("simTotalInitialColorfulEdges", totalGames, mp, true),
                    getAvg("simTotalFinalColorfulEdges", totalGames, mp, true),
                    getAvg("simTotalInitialSocialWelfare", totalGames, mp, true),
                    getAvg("simTotalFinalSocialWelfare", totalGames, mp, true),
                    getAvg("simTotalFinalColorfulEdgesForBest", totalGames, mp, true),
                    getAvg("simTotalFinalSocialWelfareForBest", totalGames, mp, true),
                    getAvg("totalJumpsForBest", totalGames, mp, true),
                    getAvg("simTotalJumps", totalGames, mp, true),
                    getAvg("simTotalJumpsForBest", totalGames, mp, true),

                    getAvg("totalInitialClusters", totalGames, mp, true),
                    getAvg("totalFinalClusters", totalGames, mp, true),
                    getAvg("totalFinalClustersOfBest", totalGames, mp, true),
                    getAvg("simTotalInitialClusters", totalGames, mp, true),
                    getAvg("simTotalFinalClusters", totalGames, mp, true),
                    getAvg("simTotalFinalClustersOfBest", totalGames, mp, true),
                    getAvg("totalAvgInitialSizeOfClusters", totalGames, mp, false),
                    getAvg("totalAvgFinalSizeOfClusters", totalGames, mp, false),
                    getAvg("totalAvgFinalSizeOfClustersOfBest", totalGames, mp, false),
                    getAvg("simTotalAvgInitialSizeOfClusters", totalGames, mp, false),
                    getAvg("simTotalAvgFinalSizeOfClusters", totalGames, mp, false),
                    getAvg("simTotalAvgFinalSizeOfClustersOfBest", totalGames, mp, false),

                    getAvg("totalInitialSegClusters", totalGames, mp, true),
                    getAvg("totalFinalSegClusters", totalGames, mp, true),
                    getAvg("totalFinalSegClustersOfBest", totalGames, mp, true),
                    getAvg("simTotalInitialSegClusters", totalGames, mp, true),
                    getAvg("simTotalFinalSegClusters", totalGames, mp, true),
                    getAvg("simTotalFinalSegClustersOfBest", totalGames, mp, true),

                    getAvgDifferently("totalAvgInitialSizeOfSegClusters", "totalGamesForSegClusterSize1", mp),
                    getAvgDifferently("totalAvgFinalSizeOfSegClusters", "totalGamesForSegClusterSize2", mp),
                    getAvgDifferently("totalAvgFinalSizeOfSegClustersOfBest", "totalGamesForSegClusterSize3", mp),
                    getAvgDifferently("simTotalAvgInitialSizeOfSegClusters", "totalGamesForSegClusterSize4", mp),
                    getAvgDifferently("simTotalAvgFinalSizeOfSegClusters", "totalGamesForSegClusterSize5", mp),
                    getAvgDifferently("simTotalAvgFinalSizeOfSegClustersOfBest", "totalGamesForSegClusterSize6", mp),

                    getAvg("0->1", totalGames, mp, true),
                    getAvg("0->1 Best", totalGames, mp, true),
                    getAvg("0->1 Sim", totalGames, mp, true),
                    getAvg("0->1 SimBest", totalGames, mp, true),
                    getAvg("0->2", totalGames, mp, true),
                    getAvg("0->2 Best", totalGames, mp, true),
                    getAvg("0->2 Sim", totalGames, mp, true),
                    getAvg("0->2 SimBest", totalGames, mp, true),
                    getAvg("0->3", totalGames, mp, true),
                    getAvg("0->3 Best", totalGames, mp, true),
                    getAvg("0->3 Sim", totalGames, mp, true),
                    getAvg("0->3 SimBest", totalGames, mp, true),
                    getAvg("0->4", totalGames, mp, true),
                    getAvg("0->4 Best", totalGames, mp, true),
                    getAvg("0->4 Sim", totalGames, mp, true),
                    getAvg("0->4 SimBest", totalGames, mp, true),
                    getAvg("1->2", totalGames, mp, true),
                    getAvg("1->2 Best", totalGames, mp, true),
                    getAvg("1->2 Sim", totalGames, mp, true),
                    getAvg("1->2 SimBest", totalGames, mp, true),
                    getAvg("1->3", totalGames, mp, true),
                    getAvg("1->3 Best", totalGames, mp, true),
                    getAvg("1->3 Sim", totalGames, mp, true),
                    getAvg("1->3 SimBest", totalGames, mp, true),
                    getAvg("1->4", totalGames, mp, true),
                    getAvg("1->4 Best", totalGames, mp, true),
                    getAvg("1->4 Sim", totalGames, mp, true),
                    getAvg("1->4 SimBest", totalGames, mp, true),
                    getAvg("2->3", totalGames, mp, true),
                    getAvg("2->3 Best", totalGames, mp, true),
                    getAvg("2->3 Sim", totalGames, mp, true),
                    getAvg("2->3 SimBest", totalGames, mp, true),
                    getAvg("2->4", totalGames, mp, true),
                    getAvg("2->4 Best", totalGames, mp, true),
                    getAvg("2->4 Sim", totalGames, mp, true),
                    getAvg("2->4 SimBest", totalGames, mp, true),
                    getAvg("3->4", totalGames, mp, true),
                    getAvg("3->4 Best", totalGames, mp, true),
                    getAvg("3->4 Sim", totalGames, mp, true),
                    getAvg("3->4 SimBest", totalGames, mp, true),

                    getAvg("initialTotalNumOfAgentsIncidentTo0CE", totalGames, mp, true),
                    getAvg("initialTotalNumOfAgentsIncidentTo1CE", totalGames, mp, true),
                    getAvg("initialTotalNumOfAgentsIncidentTo2CE", totalGames, mp, true),
                    getAvg("initialTotalNumOfAgentsIncidentTo3CE", totalGames, mp, true),
                    getAvg("initialTotalNumOfAgentsIncidentTo4CE", totalGames, mp, true),

                    getAvg("initialTotalNumOfAgentsIncidentTo0DiffTypes", totalGames, mp, true),
                    getAvg("initialTotalNumOfAgentsIncidentTo1DiffTypes", totalGames, mp, true),
                    getAvg("initialTotalNumOfAgentsIncidentTo2DiffTypes", totalGames, mp, true),
                    getAvg("initialTotalNumOfAgentsIncidentTo3DiffTypes", totalGames, mp, true),
                    getAvg("initialTotalNumOfAgentsIncidentTo4DiffTypes", totalGames, mp, true),

                    getAvg("simInitialTotalNumOfAgentsIncidentTo0CE", totalGames, mp, true),
                    getAvg("simInitialTotalNumOfAgentsIncidentTo1CE", totalGames, mp, true),
                    getAvg("simInitialTotalNumOfAgentsIncidentTo2CE", totalGames, mp, true),
                    getAvg("simInitialTotalNumOfAgentsIncidentTo3CE", totalGames, mp, true),
                    getAvg("simInitialTotalNumOfAgentsIncidentTo4CE", totalGames, mp, true),

                    getAvg("simInitialTotalNumOfAgentsIncidentTo0DiffTypes", totalGames, mp, true),
                    getAvg("simInitialTotalNumOfAgentsIncidentTo1DiffTypes", totalGames, mp, true),
                    getAvg("simInitialTotalNumOfAgentsIncidentTo2DiffTypes", totalGames, mp, true),
                    getAvg("simInitialTotalNumOfAgentsIncidentTo3DiffTypes", totalGames, mp, true),
                    getAvg("simInitialTotalNumOfAgentsIncidentTo4DiffTypes", totalGames, mp, true),

                    getAvg("finalTotalNumOfAgentsIncidentTo0CE", totalGames, mp, true),
                    getAvg("finalTotalNumOfAgentsIncidentTo1CE", totalGames, mp, true),
                    getAvg("finalTotalNumOfAgentsIncidentTo2CE", totalGames, mp, true),
                    getAvg("finalTotalNumOfAgentsIncidentTo3CE", totalGames, mp, true),
                    getAvg("finalTotalNumOfAgentsIncidentTo4CE", totalGames, mp, true),

                    getAvg("finalTotalNumOfAgentsIncidentTo0DiffTypes", totalGames, mp, true),
                    getAvg("finalTotalNumOfAgentsIncidentTo1DiffTypes", totalGames, mp, true),
                    getAvg("finalTotalNumOfAgentsIncidentTo2DiffTypes", totalGames, mp, true),
                    getAvg("finalTotalNumOfAgentsIncidentTo3DiffTypes", totalGames, mp, true),
                    getAvg("finalTotalNumOfAgentsIncidentTo4DiffTypes", totalGames, mp, true),

                    getAvg("simFinalTotalNumOfAgentsIncidentTo0CE", totalGames, mp, true),
                    getAvg("simFinalTotalNumOfAgentsIncidentTo1CE", totalGames, mp, true),
                    getAvg("simFinalTotalNumOfAgentsIncidentTo2CE", totalGames, mp, true),
                    getAvg("simFinalTotalNumOfAgentsIncidentTo3CE", totalGames, mp, true),
                    getAvg("simFinalTotalNumOfAgentsIncidentTo4CE", totalGames, mp, true),

                    getAvg("simFinalTotalNumOfAgentsIncidentTo0DiffTypes", totalGames, mp, true),
                    getAvg("simFinalTotalNumOfAgentsIncidentTo1DiffTypes", totalGames, mp, true),
                    getAvg("simFinalTotalNumOfAgentsIncidentTo2DiffTypes", totalGames, mp, true),
                    getAvg("simFinalTotalNumOfAgentsIncidentTo3DiffTypes", totalGames, mp, true),
                    getAvg("simFinalTotalNumOfAgentsIncidentTo4DiffTypes", totalGames, mp, true),

                    getAvg("finalTotalNumOfAgentsIncidentTo0CEForBest", totalGames, mp, true),
                    getAvg("finalTotalNumOfAgentsIncidentTo1CEForBest", totalGames, mp, true),
                    getAvg("finalTotalNumOfAgentsIncidentTo2CEForBest", totalGames, mp, true),
                    getAvg("finalTotalNumOfAgentsIncidentTo3CEForBest", totalGames, mp, true),
                    getAvg("finalTotalNumOfAgentsIncidentTo4CEForBest", totalGames, mp, true),

                    getAvg("finalTotalNumOfAgentsIncidentTo0DiffTypesForBest", totalGames, mp, true),
                    getAvg("finalTotalNumOfAgentsIncidentTo1DiffTypesForBest", totalGames, mp, true),
                    getAvg("finalTotalNumOfAgentsIncidentTo2DiffTypesForBest", totalGames, mp, true),
                    getAvg("finalTotalNumOfAgentsIncidentTo3DiffTypesForBest", totalGames, mp, true),
                    getAvg("finalTotalNumOfAgentsIncidentTo4DiffTypesForBest", totalGames, mp, true),

                    getAvg("simFinalTotalNumOfAgentsIncidentTo0CEForBest", totalGames, mp, true),
                    getAvg("simFinalTotalNumOfAgentsIncidentTo1CEForBest", totalGames, mp, true),
                    getAvg("simFinalTotalNumOfAgentsIncidentTo2CEForBest", totalGames, mp, true),
                    getAvg("simFinalTotalNumOfAgentsIncidentTo3CEForBest", totalGames, mp, true),
                    getAvg("simFinalTotalNumOfAgentsIncidentTo4CEForBest", totalGames, mp, true),

                    getAvg("simFinalTotalNumOfAgentsIncidentTo0DiffTypesForBest", totalGames, mp, true),
                    getAvg("simFinalTotalNumOfAgentsIncidentTo1DiffTypesForBest", totalGames, mp, true),
                    getAvg("simFinalTotalNumOfAgentsIncidentTo2DiffTypesForBest", totalGames, mp, true),
                    getAvg("simFinalTotalNumOfAgentsIncidentTo3DiffTypesForBest", totalGames, mp, true),
                    getAvg("simFinalTotalNumOfAgentsIncidentTo4DiffTypesForBest", totalGames, mp, true)
                    ));
        } catch (IOException exception) {
            throw new RuntimeException("Error when writing to csv file");
        }
    }

    private static String getAvg(String x, double totalGames, Map<String, Object> mp, boolean isInt) {
        if (isInt) {
            int xValue = ((AtomicInteger) mp.get(x)).get();
            double avg = Math.round((xValue / totalGames) * 100) / 100.0;
            return String.valueOf(avg);
        } else {
            double xValue = ((AtomicReference<Double>) mp.get(x)).get();
            double avg = Math.round((xValue / totalGames) * 100) / 100.0;
            return String.valueOf(avg);
        }
    }

    private static String getAvgOfRound(String x, double numOfTimesToRun, Map<String, AtomicInteger> mpRound) {
        Double d = mpRound.get(x).get() / numOfTimesToRun;
        return String.valueOf(Math.round(d * 100) / 100.0);
    }

    private static String getAvgDifferently(String x, String y, Map<String, Object> mp) {
        double xValue = ((AtomicReference<Double>) mp.get(x)).get();
        int yValue = ((AtomicInteger) mp.get(y)).get();
        double avg = Math.round((xValue / yValue) * 100) / 100.0;
        return String.valueOf(avg);
    }

    private static String createCsvRow(String... values) {
        return String.join(",", values).concat("\n");
    }
}
