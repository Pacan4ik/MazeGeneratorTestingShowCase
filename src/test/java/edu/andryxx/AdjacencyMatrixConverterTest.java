package edu.andryxx;

import edu.andryxx.maze.converters.AdjacencyMatrixConverter;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class AdjacencyMatrixConverterTest {

    @Test
    void convertWithEmptyMatrix() {
        AdjacencyMatrixConverter converter = new AdjacencyMatrixConverter();
        int[][] expected = {
                {1, 1, 1},
                {1, 1, 1},
                {1, 1, 1}
        };
        int[][] result = converter.convert(new Boolean[][]{}, 3, 3);
        assertArrayEquals(expected, result);
    }

    @Test
    void convertWithMultipleCellsMatrix() {
        //given
        AdjacencyMatrixConverter converter = new AdjacencyMatrixConverter();


        //when
        int[][] result = converter.convert(new Boolean[][]{
                {false, true, false, false},
                {true, false, false, true},
                {false, false, false, true},
                {false, true, true, false}
        }, 5, 5);

        //then
        int[][] expected = {
                {1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1},
                {1, 1, 1, 0, 1},
                {1, 0, 0, 0, 1},
                {1, 1, 1, 1, 1}
        };
        assertArrayEquals(expected, result);
    }

    @Test
    void convertWithDisconnectedCellsMatrix() {
        //given
        AdjacencyMatrixConverter converter = new AdjacencyMatrixConverter();


        //when
        int[][] result = converter.convert(new Boolean[][]{
                {false, false, false, false},
                {false, false, false, false},
                {false, false, false, false},
                {false, false, false, false},
        }, 5, 5);

        //then
        int[][] expected = {
                {1, 1, 1, 1, 1},
                {1, 0, 1, 0, 1},
                {1, 1, 1, 1, 1},
                {1, 0, 1, 0, 1},
                {1, 1, 1, 1, 1}
        };
        assertArrayEquals(expected, result);
    }

    @Test
    void convertWithDifferentWidthAndHeight() {
        // given
        AdjacencyMatrixConverter converter = new AdjacencyMatrixConverter();

        // when
        int[][] result = converter.convert(new Boolean[][]{
                {false, true, false, false, false, false},
                {true, false, false, false, true, false},
                {false, false, false, false, false, true},
                {false, false, false, false, true, false},
                {false, true, false, true, false, true},
                {false, false, true, false, true, false},
        }, 7, 5);

        // then
        int[][] expected = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1, 0, 1},
                {1, 1, 1, 0, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1}
        };
        assertArrayEquals(expected, result);
    }
}