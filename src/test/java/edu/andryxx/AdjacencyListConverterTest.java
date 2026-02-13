package edu.andryxx;

import edu.andryxx.maze.Coordinate;
import edu.andryxx.maze.converters.AdjacencyListConverter;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class AdjacencyListConverterTest {

    @Test
    void shouldConvertWithEmptyAdjacencyList() {
        //given
        AdjacencyListConverter converter = new AdjacencyListConverter();

        //when
        int[][] result = converter.convert(Map.of(), 2, 2);

        //then
        int[][] expected = {
                {1, 1},
                {1, 1}
        };
        assertArrayEquals(expected, result);
    }

    @Test
    void shouldConvertWithSingleCell() {
        //given
        AdjacencyListConverter converter = new AdjacencyListConverter();

        //when
        int[][] result = converter.convert(Map.of(new Coordinate(0, 0), List.of()), 1, 1);

        //then
        int[][] expected = {
                {0}
        };
        assertArrayEquals(expected, result);
    }

    @Test
    void shouldConvertWithMultipleCells() {
        //given
        AdjacencyListConverter converter = new AdjacencyListConverter();

        //when
        int[][] result = converter.convert(Map.of(
                new Coordinate(0, 0), List.of(new Coordinate(2, 0)),
                new Coordinate(0, 2), List.of(new Coordinate(0, 0)),
                new Coordinate(2, 0), List.of(new Coordinate(2, 2)),
                new Coordinate(2, 2), List.of(new Coordinate(0, 2))
        ), 3, 3);

        //then
        int[][] expected = {
                {0, 0, 0},
                {0, 1, 0},
                {0, 0, 0}
        };
        assertArrayEquals(expected, result);
    }

    @Test
    void shouldConvertWithDisconnectedCells() {
        //given
        AdjacencyListConverter converter = new AdjacencyListConverter();

        //when
        int[][] result = converter.convert(Map.of(
                new Coordinate(0, 0), List.of(),
                new Coordinate(0, 2), List.of(),
                new Coordinate(2, 0), List.of(),
                new Coordinate(2, 2), List.of()
        ), 3, 3);

        //then
        int[][] expected = {
                {0, 1, 0},
                {1, 1, 1},
                {0, 1, 0}
        };
        assertArrayEquals(expected, result);
    }

    @Test
    void shouldConvertWithDifferentWidthAndHeight() {
        //given
        AdjacencyListConverter converter = new AdjacencyListConverter();

        //when
        int[][] result = converter.convert(Map.of(
                new Coordinate(0, 0), List.of(new Coordinate(2, 0), new Coordinate(0, 2)),
                new Coordinate(2, 0), List.of(new Coordinate(3, 0)),
                new Coordinate(3, 0), List.of(new Coordinate(2, 2)),
                new Coordinate(0, 2), List.of(new Coordinate(2, 2)),
                new Coordinate(2, 2), List.of(new Coordinate(3, 2))
        ), 4, 3);

        //then
        int[][] expected = {
                {0, 0, 0, 0},
                {0, 1, 1, 0},
                {0, 0, 0, 0}
        };
        assertArrayEquals(expected, result);
    }

    @Test
    void shouldConvertWithDifferentHeightAndWidth() {
        //given
        AdjacencyListConverter converter = new AdjacencyListConverter();

        //when
        int[][] result = converter.convert(Map.of(
                new Coordinate(0, 0), List.of(new Coordinate(2, 0)),
                new Coordinate(0, 3), List.of(new Coordinate(2, 3)),
                new Coordinate(0, 1), List.of(new Coordinate(0, 2)),
                new Coordinate(2, 1), List.of(new Coordinate(2, 2))
        ), 3, 4);

        //then
        int[][] expected = {
                {0, 0, 0},
                {0, 1, 0},
                {0, 1, 0},
                {0, 0, 0}
        };
        assertArrayEquals(expected, result);
    }
}
