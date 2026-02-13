package edu.andryxx;

import edu.andryxx.cli.IOUserInteraction;
import edu.andryxx.cli.Menu;
import edu.andryxx.input.InputDTO;
import edu.andryxx.input.InputDTOBinder;
import edu.andryxx.maze.Coordinate;
import edu.andryxx.maze.analyzers.MazeAnalyzer;
import edu.andryxx.maze.analyzers.MazeRecommendationUtility;
import edu.andryxx.maze.converters.AdjacencyListConverter;
import edu.andryxx.maze.converters.AdjacencyMatrixConverter;
import edu.andryxx.maze.converters.MazeConverter;
import edu.andryxx.maze.generators.PrimAdjacencyListGenerator;
import edu.andryxx.maze.generators.PrimAdjacencyMatrixGenerator;
import edu.andryxx.maze.visualizers.JsonVisualizer;
import edu.andryxx.maze.visualizers.StringVisualizer;
import edu.andryxx.maze.visualizers.Visualizer;
import jakarta.validation.ValidationException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class App {
    public static final MazeConverter<Boolean[][]> MATRIX_CONVERTER = new AdjacencyMatrixConverter();
    public static final MazeConverter<Map<Coordinate, List<Coordinate>>> LIST_CONVERTER = new AdjacencyListConverter();
    private static final String ENTER_A_NUMBER = "Enter a number: ";
    private static final String INVALID_INPUT = "Invalid input: ";
    private static final Visualizer<String> STRING_VISUALIZER = new StringVisualizer();
    private static final Visualizer<String> JSON_VISUALIZER = new JsonVisualizer();
    private static final MazeAnalyzer MAZE_ANALYZER = new MazeAnalyzer();

    private final Menu menu;
    private final IOUserInteraction io;
    private final InputDTOBinder binder;
    private final PrimAdjacencyMatrixGenerator adjacencyMatrixGenerator;
    private final PrimAdjacencyListGenerator adjacencyListGenerator;

    private InputDTO inputDTO;
    private int[][] maze = null;

    public App(Menu menu,
               IOUserInteraction io,
               InputDTOBinder binder,
               PrimAdjacencyMatrixGenerator adjacencyMatrixGenerator,
               PrimAdjacencyListGenerator adjacencyListGenerator) {
        this.menu = menu;
        this.io = io;
        this.binder = binder;
        this.adjacencyMatrixGenerator = adjacencyMatrixGenerator;
        this.adjacencyListGenerator = adjacencyListGenerator;
    }

    public void run() {
        Menu.MenuChoice mainMenuChoice = null;
        do {
            try {
                io.printLine(menu.getMainMenuInfo());
                mainMenuChoice = selectChoice(menu::getMainMenuChoice);
                switch (mainMenuChoice) {
                    case INFO:
                        io.printLine(menu.getInfo());
                        break;
                    case INPUT:
                        io.printLine(menu.getInputChoiceInfo());
                        inputDTO = getInput();
                        maze = null;
                        break;
                    case ALGORITHM:
                        if (inputDTO == null) {
                            io.printError("Please enter input first.");
                            break;
                        }
                        io.printLine(menu.getAlgorithmChoiceInfo());
                        maze = getMaze();
                        break;
                    case OUTPUT:
                        if (maze == null) {
                            io.printError("Please generate maze first.");
                            break;
                        }
                        io.printLine(menu.getOutputChoiceInfo());
                        generateOutput();
                        break;
                    case EXIT:
                        break;
                    case null, default:
                        throw new RuntimeException("Unknown main menu choice: " + mainMenuChoice);
                }
            } catch (Exception e) {
                io.printError(e.getMessage());
            }
        } while (mainMenuChoice != Menu.MenuChoice.EXIT);
    }

    private void generateOutput() throws IOException {
        Menu.OutputType outputType = selectChoice(menu::getOutputChoice);
        switch (outputType) {
            case CONSOLE_JSON:
                String json = JSON_VISUALIZER.visualize(maze, '1', '0');
                io.printLine(json);
                break;
            case VISUALIZATION:
                String raw = STRING_VISUALIZER.visualize(maze, '#', ' ');
                io.printLine(raw);
                break;
            case JSON_FILE:
                io.printLine("Enter path to JSON file:");
                String path = io.readLine();
                String jsonToFile = JSON_VISUALIZER.visualize(maze, '1', '0');
                Files.writeString(Paths.get(path), jsonToFile);
                break;
            case RECOMMENDATION:
                io.printLine(MazeRecommendationUtility.generateRecommendations(MAZE_ANALYZER.analyze(maze), inputDTO));
                break;
            case null, default:
                throw new RuntimeException("Unknown output type: " + outputType);
        }
    }

    private int[][] getMaze() {
        Menu.Algorithm algorithm = selectChoice(menu::getAlgorithm);
        int[][] maze = null;
        switch (algorithm) {
            case PRIM_ADJACENCY_MATRIX:
                BenchmarkUtil.BenchmarkResult<Boolean[][]> result = BenchmarkUtil.measure(() ->
                        adjacencyMatrixGenerator.generateMaze(inputDTO)
                );
                io.printLine("Time: " + result.timeMillis() + " ms");
                io.printLine("Memory: " + result.memoryBytes() + " bytes");
                maze = MATRIX_CONVERTER.convert(result.result(), inputDTO.width(), inputDTO.height());
                break;
            case PRIM_ADJACENCY_LIST:
                BenchmarkUtil.BenchmarkResult<Map<Coordinate, List<Coordinate>>> result2 = BenchmarkUtil.measure(() ->
                        adjacencyListGenerator.generateMaze(inputDTO)
                );
                io.printLine("Time: " + result2.timeMillis() + " ms");
                io.printLine("Memory: " + result2.memoryBytes() + " bytes");
                maze = LIST_CONVERTER.convert(result2.result(), inputDTO.width(), inputDTO.height());
                break;
            case null:
            default:
                throw new RuntimeException("Unknown algorithm: " + algorithm);
        }
        return maze;
    }

    private InputDTO getInput() throws ValidationException, IOException {
        Menu.InputType inputType = selectChoice(menu::getInputChoice);
        InputDTO inputDTO;
        switch (inputType) {
            case MANUAL:
                io.printLine("width");
                int width = getUserIntUntilSatisfied();
                io.printLine("height");
                int height = getUserIntUntilSatisfied();
                io.printLine("weights (delimiter - space)");
                int[] weights = getUserIntArrUntilSatisfied();
                io.printLine("startPoint x");
                int x = getUserIntUntilSatisfied();
                io.printLine("startPoint y");
                int y = getUserIntUntilSatisfied();
                inputDTO = binder.bind(width, height, weights, x, y);
                break;
            case JSON_FILE:
                io.printLine("Enter path to JSON file:");
                inputDTO = binder.bind(Path.of(io.readLine()));
                break;
            case JSON_STRING:
                io.printLine("Enter JSON string:");
                inputDTO = binder.bind(io.readLine());
                break;
            default:
                throw new RuntimeException("Unknown input type: " + inputType);
        }
        return inputDTO;
    }

    private <T> T selectChoice(Function<Integer, T> selectFunction) {
        return selectFunction.apply(getUserIntUntilSatisfied());
    }

    private int getUserIntUntilSatisfied() {
        boolean isSatisfied = false;
        int userInt = 0;
        do {
            try {
                userInt = getUserInt();
//                isSatisfied = true;
                break; //TODO
            } catch (NumberFormatException e) {
//                io.printError(e.getMessage());
//                e.printStackTrace(System.out);
            }
//        } while (!isSatisfied);
        } while (true);
        return userInt;
    }

    private int getUserInt() throws NumberFormatException {
        io.printLine(ENTER_A_NUMBER);
        String input = io.readLine();
//        if (!input.matches("-?\\d+")) {
//            throw new NumberFormatException(INVALID_INPUT + input);
//        }
        int num = Integer.parseInt(input); // CWE 190?
        if (num < 0) {
            throw new NumberFormatException(INVALID_INPUT + input);
        } //TODO
//        return Integer.parseInt(input);
        return num;
    }

    private int[] getUserIntArrUntilSatisfied() {
        boolean validWeights = false;
        int[] weights = null;

        while (!validWeights) {
            try {
                String[] weightsStr = io.readLine().trim().split(" ");
                weights = new int[weightsStr.length];
                for (int i = 0; i < weightsStr.length; i++) {
                    weights[i] = Integer.parseInt(weightsStr[i]);
                }
                validWeights = true;
            } catch (NumberFormatException e) {
                io.printError("Invalid input. Please enter integers separated by spaces.");
            }
        }
        return weights;
    }
}
