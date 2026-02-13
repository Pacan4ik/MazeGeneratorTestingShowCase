package edu.andryxx.maze;

public class CoordinateMapperUtility {

    private static final String BOUNDS_MUST_BE_ODD_NUMBERS = "Bounds must be odd numbers.";
    private static final String COORDINATES_MUST_BE_ODD_NUMBERS = "Coordinates must be odd numbers.";
    private static final String INDEX_OUT_OF_BOUNDS = "Index out of bounds.";

    private CoordinateMapperUtility() {
    }

    public static int toIndex(Coordinate coord, int maxX, int maxY) {
        if (maxX % 2 == 0 || maxY % 2 == 0) {
            throw new IllegalArgumentException(BOUNDS_MUST_BE_ODD_NUMBERS);
        }
        if (coord.x() % 2 == 0 || coord.y() % 2 == 0) {
            throw new IllegalArgumentException(COORDINATES_MUST_BE_ODD_NUMBERS);
        }
        if (coord.x() > maxX || coord.y() > maxY) {
            throw new IllegalArgumentException(INDEX_OUT_OF_BOUNDS);
        }
        int numCols = (maxX - 1) / 2 + 1;
        int xIndex = (coord.x() - 1) / 2;
        int yIndex = (coord.y() - 1) / 2;
        return yIndex * numCols + xIndex;
    }

    public static Coordinate fromIndex(int index, int maxX, int maxY) {
        if (maxX % 2 == 0 || maxY % 2 == 0) {
            throw new IllegalArgumentException(BOUNDS_MUST_BE_ODD_NUMBERS);
        }
        int numCols = (maxX - 1) / 2 + 1;
        int totalCells = numCols * ((maxY - 1) / 2 + 1);
        if (index < 0 || index >= totalCells) {
            throw new IllegalArgumentException(INDEX_OUT_OF_BOUNDS);
        }
        int yIndex = index / numCols;
        int xIndex = index % numCols;
        return new Coordinate(2 * xIndex + 1, 2 * yIndex + 1);
    }
}