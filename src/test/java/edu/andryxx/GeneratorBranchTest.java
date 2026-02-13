package edu.andryxx;

import edu.andryxx.input.InputDTO;
import edu.andryxx.maze.Coordinate;
import edu.andryxx.maze.converters.AdjacencyListConverter;
import edu.andryxx.maze.converters.AdjacencyMatrixConverter;
import edu.andryxx.maze.generators.MazeGenerator;
import edu.andryxx.maze.generators.PrimAdjacencyListGenerator;
import edu.andryxx.maze.generators.PrimAdjacencyMatrixGenerator;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class GeneratorBranchTest {
    @Test
    void branchTestList() {
        //given
        MazeGenerator<Map<Coordinate, List<Coordinate>>> generator = new PrimAdjacencyListGenerator();
        InputDTO input = new InputDTO(5, 5, new int[]{0, 0, 1, 1},
                new InputDTO.StartPoint(1, 1));

        //when
        var maze = generator.generateMaze(input);

        //then
        int[][] intsMaze = new AdjacencyListConverter().convert(maze, 5, 5);
        int[][] expectedMaze = {
                {1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1},
                {1, 0, 1, 1, 1},
                {1, 0, 0, 0, 1},
                {1, 1, 1, 1, 1}
        };
        assertArrayEquals(expectedMaze, intsMaze);
    }

    @Test
    void branchTestArray() {
        //given
        MazeGenerator<Boolean[][]> generator = new PrimAdjacencyMatrixGenerator();
        InputDTO input = new InputDTO(5, 5, new int[]{0, 0, 1, 1},
                new InputDTO.StartPoint(1, 1));

        //when
        var maze = generator.generateMaze(input);

        //then
        int[][] intsMaze = new AdjacencyMatrixConverter().convert(maze, 5, 5);
        int[][] expectedMaze = {
                {1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1},
                {1, 0, 1, 1, 1},
                {1, 0, 0, 0, 1},
                {1, 1, 1, 1, 1}
        };
        assertArrayEquals(expectedMaze, intsMaze);
    }
}
