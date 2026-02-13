package edu.andryxx;

import edu.andryxx.input.InputDTO;
import edu.andryxx.maze.Coordinate;
import edu.andryxx.maze.CoordinateMapperUtility;
import edu.andryxx.maze.generators.MazeGenerator;
import edu.andryxx.maze.generators.PrimAdjacencyListGenerator;
import edu.andryxx.maze.generators.PrimAdjacencyMatrixGenerator;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;
import java.util.Map;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.in;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.lessThanOrEqualTo;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GeneratorsTest {

    @ParameterizedTest
    @CsvSource({
            "0, 5, 1, 1, 'Width must be a positive odd number.'",
            "-1, 5, 1, 1, 'Width must be a positive odd number.'",
            "4, 5, 1, 1, 'Width must be a positive odd number.'",
            "5, 0, 1, 1, 'Height must be a positive odd number.'",
            "5, -1, 1, 1, 'Height must be a positive odd number.'",
            "5, 4, 1, 1, 'Height must be a positive odd number.'",
            "5, 5, 0, 1, 'Start point coordinates must be within the maze boundaries.'",
            "5, 5, 1, 0, 'Start point coordinates must be within the maze boundaries.'",
            "5, 5, 6, 1, 'Start point coordinates must be within the maze boundaries.'",
            "5, 5, 1, 6, 'Start point coordinates must be within the maze boundaries.'",
            "5, 5, -1, 3, 'Start point coordinates must be within the maze boundaries.'",
            "5, 5, 3, -1, 'Start point coordinates must be within the maze boundaries.'",
            "5, 5, 2, 1, 'Start point coordinates must be positive odd numbers.'",
            "5, 5, 1, 2, 'Start point coordinates must be positive odd numbers.'"
    })
    void testInvalidParameters(int width, int height, int startX, int startY, String expectedMessage) {
        //given
        InputDTO inputDTO = new InputDTO(width, height, new int[]{1}, new InputDTO.StartPoint(startX, startY));
        MazeGenerator<Object> generator = new MazeGenerator<>() {
            @Override
            protected Object generate(Coordinate start) {
                return null;
            }

            @Override
            protected Object initGraph() {
                return null;
            }
        };

        //when
        Executable executable = () -> generator.generateMaze(inputDTO);

        //then
        Exception exception = assertThrows(IllegalArgumentException.class, executable);
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    void shouldReturnsCorrectAdjacencyMatrix() {
        //given
        InputDTO inputDTO = new InputDTO(11, 11, new int[]{1}, new InputDTO.StartPoint(1, 1));
        MazeGenerator<Boolean[][]> generator = new PrimAdjacencyMatrixGenerator();

        //when
        Boolean[][] graph = generator.generateMaze(inputDTO);

        //then
        assertEquals(25, graph.length);
        for (Boolean[] row : graph) {
            Assumptions.assumeTrue(row.length == graph.length);
            int count = 0;
            for (Boolean cell : row) {
                if (cell) {
                    count++;
                }
            }
            assertTrue(count <= 4);
        }
        for (int i = 0; i < 25; i++) {
            for (int j = 0; j < 25; j++) {
                assertEquals(graph[i][j], graph[j][i]);
            }
        }
    }

    @Test
    void shouldGenerateSameMaze() {
        //given
        InputDTO inputDTO = new InputDTO(11, 11, new int[]{1}, new InputDTO.StartPoint(1, 1));
        MazeGenerator<Map<Coordinate, List<Coordinate>>> generator = new PrimAdjacencyListGenerator();

        //when
        var graph1 = generator.generateMaze(inputDTO);
        var graph2 = generator.generateMaze(inputDTO);

        //then
        assertEquals(graph1, graph2);
    }

    @Test
    void shouldReturnsCorrectAdjacencyList() {
        //given
        InputDTO inputDTO = new InputDTO(11, 11, new int[]{1}, new InputDTO.StartPoint(1, 1));
        MazeGenerator<Map<Coordinate, List<Coordinate>>> generator = new PrimAdjacencyListGenerator();

        //when
        var graph = generator.generateMaze(inputDTO);

        //then
        assertThat(graph.entrySet(), hasSize(25));
        assertThat(graph.entrySet(), everyItem(notNullValue()));
        assertThat(graph.values(), everyItem(hasSize(lessThanOrEqualTo(4))));
        assertThat(graph.values(), everyItem(everyItem(is(in(graph.keySet())))));
    }

    @Test
    void shouldReturnsSameGraph() {
        //given
        InputDTO inputDTO = new InputDTO(507, 225, new int[]{1, 10, 1, 2, 3, 15, 4}, new InputDTO.StartPoint(33, 11));
        MazeGenerator<Boolean[][]> matrixGenerator = new PrimAdjacencyMatrixGenerator();
        MazeGenerator<Map<Coordinate, List<Coordinate>>> listGenerator = new PrimAdjacencyListGenerator();

        //when
        Boolean[][] matrixGraph = matrixGenerator.generateMaze(inputDTO);
        Map<Coordinate, List<Coordinate>> listGraph = listGenerator.generateMaze(inputDTO);

        //then
        int maxX = 505;
        int maxY = 223;
        for (Map.Entry<Coordinate, List<Coordinate>> entry : listGraph.entrySet()) {
            Coordinate key = entry.getKey();
            int fromIndex = CoordinateMapperUtility.toIndex(key, maxX, maxY);
            for (Coordinate neighbor : entry.getValue()) {
                int toIndex = CoordinateMapperUtility.toIndex(neighbor, maxX, maxY);
                assertThat(matrixGraph[fromIndex][toIndex], is(true));
            }
        }
    }
}
