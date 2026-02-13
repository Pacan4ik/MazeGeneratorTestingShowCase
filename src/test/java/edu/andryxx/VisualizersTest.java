package edu.andryxx;

import edu.andryxx.maze.visualizers.JsonVisualizer;
import edu.andryxx.maze.visualizers.StringVisualizer;
import edu.andryxx.maze.visualizers.Visualizer;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VisualizersTest {

    private static Stream<Arguments> provideVisualizersAndExpectedResults() {
        return Stream.of(
                Arguments.of(new JsonVisualizer(), """
                        {
                          "maze": [
                            ["#", " "],
                            [" ", "#"]
                          ]
                        }"""),
                Arguments.of(new StringVisualizer(), "# \n #")
        );
    }

    @ParameterizedTest
    @MethodSource("provideVisualizersAndExpectedResults")
    void shouldVisualizeWithDefaultConstructor(Visualizer<String> visualizer, String expected) {
        //given
        int[][] maze = {
                {1, 0},
                {0, 1}
        };

        //when
        String res = visualizer.visualize(maze, '#', ' ');

        //then
        assertEquals(expected, res);
    }

    private static Stream<Arguments> provideVisualizersAndExpectedResultsForInt() {
        return Stream.of(
                Arguments.of(new JsonVisualizer(), """
                        {
                          "maze": [
                            [1, 0],
                            [0, 1]
                          ]
                        }"""),
                Arguments.of(new StringVisualizer(), "10\n01")
        );
    }

    @ParameterizedTest
    @MethodSource("provideVisualizersAndExpectedResultsForInt")
    void shouldVisualizeWithDefaultConstructorForcingToJsonInt(Visualizer<String> visualizer, String expected) {
        //given
        int[][] maze = {
                {1, 0},
                {0, 1}
        };

        //when
        String res = visualizer.visualize(maze, '1', '0');

        //then
        assertEquals(expected, res);
    }


    private static Stream<Arguments> provideVisualizersAndExpectedResultsForForceToChar() {
        return Stream.of(
                Arguments.of(new JsonVisualizer(true), """
                        {
                          "maze": [
                            ["1", "0"],
                            ["0", "1"]
                          ]
                        }"""),
                Arguments.of(new StringVisualizer(), "10\n01")
        );
    }

    @ParameterizedTest
    @MethodSource("provideVisualizersAndExpectedResultsForForceToChar")
    void shouldVisualizeWithForceToCharTrue(Visualizer<String> visualizer, String expected) {
        //given
        int[][] maze = {
                {1, 0},
                {0, 1}
        };

        //when
        String res = visualizer.visualize(maze, '1', '0');

        //then
        assertEquals(expected, res);
    }

    private static Stream<Arguments> provideVisualizersAndExpectedResultsForEmptyMaze() {
        return Stream.of(
                Arguments.of(new JsonVisualizer(), """
                        {
                          "maze": [
                          ]
                        }"""),
                Arguments.of(new StringVisualizer(), "")
        );
    }

    @ParameterizedTest
    @MethodSource("provideVisualizersAndExpectedResultsForEmptyMaze")
    void shouldVisualizeWithEmptyMaze(Visualizer<String> visualizer, String expected) {
        //given
        int[][] maze = {};

        //when
        String res = visualizer.visualize(maze, '#', ' ');

        //then
        assertEquals(expected, res);
    }

    private static Stream<Arguments> provideVisualizersAndExpectedResultsForSingleElementMaze() {
        return Stream.of(
                Arguments.of(new JsonVisualizer(), """
                        {
                          "maze": [
                            ["#"]
                          ]
                        }"""),
                Arguments.of(new StringVisualizer(), "#")
        );
    }

    @ParameterizedTest
    @MethodSource("provideVisualizersAndExpectedResultsForSingleElementMaze")
    void shouldVisualizeWithSingleElementMaze(Visualizer<String> visualizer, String expected) {
        //given
        int[][] maze = {
                {1}
        };

        //when
        String res = visualizer.visualize(maze, '#', ' ');

        //then
        assertEquals(expected, res);
    }

    private static Stream<Arguments> provideVisualizersAndExpectedResultsForDifferentSizes() {
        return Stream.of(
                Arguments.of(new JsonVisualizer(), """
                        {
                          "maze": [
                            ["#", " ", " ", "#"],
                            [" ", "#", " ", "#"]
                          ]
                        }"""),
                Arguments.of(new StringVisualizer(), "#  #\n # #")
        );
    }

    @ParameterizedTest
    @MethodSource("provideVisualizersAndExpectedResultsForDifferentSizes")
    void shouldVisualizeWithDifferentSizes(Visualizer<String> visualizer, String expected) {
        //given
        int[][] maze = {
                {1, 0, 0, 1},
                {0, 1, 0, 1}
        };

        //when
        String res = visualizer.visualize(maze, '#', ' ');

        //then
        assertEquals(expected, res);
    }
}
