package edu.andryxx.maze.converters;

import edu.andryxx.maze.Coordinate;

import static edu.andryxx.maze.CoordinateMapperUtility.fromIndex;

public class AdjacencyMatrixConverter implements MazeConverter<Boolean[][]> {


    @Override
    public int[][] convert(Boolean[][] adjacencyMatrix, int width, int height) {
        final int maxX = width - 2;
        final int maxY = height - 2;
        int[][] maze = new int[height][width];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                maze[y][x] = 1;
            }
        }

        for (int i = 0; i < adjacencyMatrix.length; i++) {
            Coordinate coord = fromIndex(i, maxX, maxY);
            int mazeX = coord.x();
            int mazeY = coord.y();
            maze[mazeY][mazeX] = 0;

            for (int j = 0; j < i; j++) {
                if (adjacencyMatrix[i][j]) {
                    Coordinate neighbor = fromIndex(j, maxX, maxY);
                    maze[neighbor.y()][neighbor.x()] = 0;
                    int wallX = (coord.x() + neighbor.x() + 1) / 2;
                    int wallY = (coord.y() + neighbor.y() + 1) / 2;
                    maze[wallY][wallX] = 0;
                }
            }
        }
        return maze;
    }
}
