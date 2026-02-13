package edu.andryxx;

import edu.andryxx.maze.Coordinate;
import edu.andryxx.maze.CoordinateMapperUtility;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CoordinateMapperUtilityTest {

    @Test
    void shouldReturnsIndexWhenValidOddCoordinates() {
        //given
        Coordinate coord = new Coordinate(3, 5);

        //when
        int index = CoordinateMapperUtility.toIndex(coord, 7, 7);

        //then
        assertEquals(9, index);
    }

    @Test
    void shouldThrowIllegalArgumentWhenMaxXEven() {
        //given
        Coordinate coord = new Coordinate(3, 5);

        //when
        Executable executable = () -> CoordinateMapperUtility.toIndex(coord, 8, 7);

        //then
        assertThrows(IllegalArgumentException.class, executable);
    }

    @Test
    void shouldThrowIllegalArgumentWhenMaxYEven() {
        //given
        Coordinate coord = new Coordinate(3, 5);

        //when
        Executable executable = () -> CoordinateMapperUtility.toIndex(coord, 7, 8);

        //then
        assertThrows(IllegalArgumentException.class, executable);
    }


    @Test
    void shouldThrowIllegalArgumentWhenXCoordEven() {
        //given
        Coordinate coord = new Coordinate(4, 5);

        //when
        Executable executable = () -> CoordinateMapperUtility.toIndex(coord, 7, 7);

        //then
        assertThrows(IllegalArgumentException.class, executable);
    }

    @Test
    void shouldThrowIllegalArgumentWhenYCoordEven() {
        //given
        Coordinate coord = new Coordinate(3, 4);

        //when
        Executable executable = () -> CoordinateMapperUtility.toIndex(coord, 7, 7);

        //then
        assertThrows(IllegalArgumentException.class, executable);
    }

    @Test
    void shouldThrowIllegalArgumentWhenCoordsOutOfBounds() {
        //given
        Coordinate coord = new Coordinate(9, 5);

        //when
        Executable executable = () -> CoordinateMapperUtility.toIndex(coord, 7, 7);

        //then
        assertThrows(IllegalArgumentException.class, executable);
    }

    @Test
    void shouldReturnsCorrectCoordinateFromIndex() {
        //given
        int index = 17;
        int maxX = 5;
        int maxY = 11;

        //when
        Coordinate coord = CoordinateMapperUtility.fromIndex(index, maxX, maxY);

        //then
        assertEquals(new Coordinate(5, 11), coord);
    }

    @Test
    void shouldThrowIllegalArgumentWhenMaxYEvenFromIndex() {
        //given
        int index = 4;
        int maxX = 8;
        int maxY = 7;

        //when
        Executable executable = () -> CoordinateMapperUtility.fromIndex(index, maxX, maxY);

        //then
        assertThrows(IllegalArgumentException.class, executable);
    }

    @Test
    void shouldThrowIllegalArgumentWhenMaxXEvenFromIndex() {
        //given
        int index = 4;
        int maxX = 7;
        int maxY = 8;

        //when
        Executable executable = () -> CoordinateMapperUtility.fromIndex(index, maxX, maxY);

        //then
        assertThrows(IllegalArgumentException.class, executable);
    }

    @Test
    void shouldThrowIllegalArgumentWhenNegativeIndex() {
        //given
        int index = -1;
        int maxX = 7;
        int maxY = 7;

        //when
        Executable executable = () -> CoordinateMapperUtility.fromIndex(index, maxX, maxY);

        //then
        assertThrows(IllegalArgumentException.class, executable);
    }

    @Test
    void shouldThrowIllegalArgumentWhenIndexOutOfBounds() {
        //given
        int index = 12;
        int maxX = 3;
        int maxY = 11;

        //when
        Executable executable = () -> CoordinateMapperUtility.fromIndex(index, maxX, maxY);

        //then
        assertThrows(IllegalArgumentException.class, executable);
    }
}