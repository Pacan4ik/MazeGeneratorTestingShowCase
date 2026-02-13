package edu.andryxx.BDD.steps;

import edu.andryxx.BenchmarkUtil;
import edu.andryxx.GeneratorsTest;
import edu.andryxx.input.InputDTO;
import edu.andryxx.maze.Coordinate;
import edu.andryxx.maze.converters.AdjacencyListConverter;
import edu.andryxx.maze.converters.AdjacencyMatrixConverter;
import edu.andryxx.maze.generators.MazeGenerator;
import edu.andryxx.maze.generators.PrimAdjacencyListGenerator;
import edu.andryxx.maze.generators.PrimAdjacencyMatrixGenerator;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.io.BufferedReader;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class GenerationDefs {
    MazeGenerator<?> generator;
    InputDTO inputDTO;
    int[][] maze;
    int[][] anotherMaze;
    String generatorType;
    URI setURI;
    private final StringBuilder report = new StringBuilder();

    final AdjacencyMatrixConverter adjacencyMatrixConverter = new AdjacencyMatrixConverter();
    final AdjacencyListConverter adjacencyListConverter = new AdjacencyListConverter();

    @Given("I have selected {string} generator")
    public void iHaveSelectedGenerator(String generator) {
        switch (generator) {
            case "PrimAdjacencyListGenerator" -> {
                generatorType = "list";
                this.generator = new PrimAdjacencyListGenerator();
            }
            case "PrimAdjacencyMatrixGenerator" -> {
                generatorType = "matrix";
                this.generator = new PrimAdjacencyMatrixGenerator();
            }
            default -> throw new IllegalArgumentException("Unknown generator: " + generator);
        }
    }

    @Given("I have entered the parameters")
    public void iHaveEnteredTheParameters(DataTable dataTable) {
        Map<String, String> params = dataTable.asMap(String.class, String.class);
        int width = Integer.parseInt(params.get("width"));
        int height = Integer.parseInt(params.get("height"));
        int startX = Integer.parseInt(params.get("startPointx"));
        int startY = Integer.parseInt(params.get("startPointy"));
        String weightsStr = params.get("weights");

        int[] weights = Arrays.stream(weightsStr.replaceAll("[\\[\\]\\s]", "").split(","))
                .mapToInt(Integer::parseInt)
                .toArray();
        inputDTO = new InputDTO(width, height, weights, new InputDTO.StartPoint(startX, startY));
    }

    @When("I generate a maze")
    public void iGenerateAMaze() {
        maze = generateAndConvertMaze();
    }


    @When("I generate another maze")
    public void iGenerateAnotherMaze() {
        anotherMaze = generateAndConvertMaze();
    }

    private int[][] generateAndConvertMaze() {
        Object generated = generator.generateMaze(inputDTO);

        return switch (generatorType) {
            case "matrix" -> adjacencyMatrixConverter.convert((Boolean[][]) generated,
                    inputDTO.width(), inputDTO.height());
            case "list" -> adjacencyListConverter.convert((Map<Coordinate, List<Coordinate>>) generated, //erasing type
                    inputDTO.width(), inputDTO.height());
            default -> throw new IllegalStateException("Unexpected generator type: " + generatorType);
        };

    }

    @Then("Maze should be correct")
    public void mazeShouldBeCorrect() {
        Assertions.assertTrue(isFullyConnected(maze), "Generated maze is not fully connected");
    }

    @Then("Another maze should be correct")
    public void anotherMazeShouldBeCorrect() {
        Assertions.assertTrue(isFullyConnected(anotherMaze), "Another maze is not fully connected");
    }

    @Then("Maze should have size {int} x {int}")
    public void mazeShouldHaveSize(int width, int height) {
        Assertions.assertEquals(width, maze[0].length);
        Assertions.assertEquals(height, maze.length);
    }

    @Then("Another maze should have size {int} x {int}")
    public void anotherMazeShouldHaveSize(int width, int height) {
        Assertions.assertEquals(width, anotherMaze[0].length);
        Assertions.assertEquals(height, anotherMaze.length);
    }

    @Then("Mazes should be equal")
    public void mazesShouldBeEqual() {
        assertThat(maze, equalTo(anotherMaze));
    }

    @Given("I selected test sets from the {string}")
    public void iSelectedTestSetsFromTheFileFile(String path) throws URISyntaxException {
        setURI = Objects.requireNonNull(GeneratorsTest.class.getResource(path)).toURI();
    }

    @When("I start stress testing")
    public void iStartStressTesting() throws IOException {
        Path path = Paths.get(setURI);
        long totalMillis = 0;
        long totalMemory = 0;
        int count = 0;

        List<String> csvRows = new ArrayList<>();
        csvRows.add("No,File URI,Width,Height,Weights,StartX,StartY,Time (ms)");

        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String header = reader.readLine();
            String line;

            while ((line = reader.readLine()) != null) {
                InputDTO inputDTO = parseInputDTO(line);

                BenchmarkUtil.BenchmarkResult<Object> result = BenchmarkUtil.measure(
                        () -> generator.generateMaze(inputDTO)
                );

                String formattedDuration = formatTime(result.timeMillis());
                totalMemory += result.memoryBytes();

                report.append(String.format("Run #%d: %s \t| input: %s \t| Memory: %d bytes%n",
                        count + 1, formattedDuration, line, result.memoryBytes()));

                totalMillis += result.timeMillis();

                csvRows.add(String.format("%d,%s,%d,%d,\"%s\",%d,%d,%d",
                        count + 1,
                        setURI,
                        inputDTO.width(),
                        inputDTO.height(),
                        Arrays.toString(inputDTO.weights()),
                        inputDTO.startPoint().x(),
                        inputDTO.startPoint().y(),
                        result.timeMillis()
                ));

                count++;
            }
        }

        String formattedTotalTime = formatTime(totalMillis);
        String formattedAvgTime = formatTime(totalMillis / count);

        report.append(System.lineSeparator());
        report.append(String.format("Total runs: %d%n", count));
        report.append(String.format("Total time: %s%n", formattedTotalTime));
        report.append(String.format("Average time: %s%n", formattedAvgTime));
        report.append(String.format("Total memory used: %d bytes%n", totalMemory));

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
        String timestamp = LocalDateTime.now().format(formatter);

        String fileName = String.format("benchmark_results_%s.csv", timestamp);
        Path csvOutput = Paths.get("benchmarks", fileName);
        Files.createDirectories(csvOutput.getParent());
        Files.write(csvOutput, csvRows, StandardCharsets.UTF_8);
    }

    private String formatTime(long millis) {
        if (millis >= 1000) {
            return String.format("%.3f s", millis / 1000.0);
        } else {
            return String.format("%d ms", millis);
        }
    }


    @Then("I should see the results of stress testing")
    public void iShouldSeeTheResultsOfStressTesting() {
        System.out.println(report);
        Assertions.assertFalse(report.toString().isEmpty(), "Report is empty");
    }

    private InputDTO parseInputDTO(String line) {
        Pattern pattern = Pattern.compile(
                "^\\s*(\\d+)\\s*,\\s*(\\d+)\\s*,\\s*\\[(.*?)]\\s*,\\s*(\\d+)\\s*,\\s*(\\d+)\\s*$"
        );
        Matcher matcher = pattern.matcher(line);

        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid input format: " + line);
        }

        int width = Integer.parseInt(matcher.group(1));
        int height = Integer.parseInt(matcher.group(2));
        String weightsStr = matcher.group(3);
        int startX = Integer.parseInt(matcher.group(4));
        int startY = Integer.parseInt(matcher.group(5));

        int[] weights = Arrays.stream(weightsStr.split(","))
                .map(String::trim)
                .mapToInt(Integer::parseInt)
                .toArray();

        return new InputDTO(width, height, weights, new InputDTO.StartPoint(startX, startY));
    }

    private boolean isFullyConnected(int[][] maze) {
        int rows = maze.length;
        int cols = maze[0].length;
        boolean[][] visited = new boolean[rows][cols];

        int startX = -1, startY = -1;
        int totalOpen = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (maze[i][j] == 0) {
                    totalOpen++;
                    if (startX == -1) {
                        startX = i;
                        startY = j;
                    }
                }
            }
        }

        if (startX == -1) return true;

        int reachable = dfsMark(maze, startX, startY, visited);
        return reachable == totalOpen;
    }

    private int dfsMark(int[][] maze, int x, int y, boolean[][] visited) {
        int rows = maze.length;
        int cols = maze[0].length;
        Stack<int[]> stack = new Stack<>();
        stack.push(new int[]{x, y});
        visited[x][y] = true;
        int count = 1;

        int[][] directions = {
                {-1, 0}, {1, 0}, {0, -1}, {0, 1}
        };

        while (!stack.isEmpty()) {
            int[] current = stack.pop();
            int cx = current[0], cy = current[1];

            for (int[] dir : directions) {
                int nx = cx + dir[0], ny = cy + dir[1];
                if (nx >= 0 && ny >= 0 && nx < rows && ny < cols &&
                    maze[nx][ny] == 0 && !visited[nx][ny]) {
                    visited[nx][ny] = true;
                    stack.push(new int[]{nx, ny});
                    count++;
                }
            }
        }

        return count;
    }


}
