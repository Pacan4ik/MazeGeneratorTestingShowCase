package edu.andryxx.maze.converters;

import edu.andryxx.maze.Coordinate;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class AdjacencyListConverter implements MazeConverter<Map<Coordinate, List<Coordinate>>> {
    @Override
    public int[][] convert(Map<Coordinate, List<Coordinate>> adjacencyList, int width, int height) {
        int[][] maze = new int[height][width];

        for (int[] row : maze) {
            Arrays.fill(row, 1);
        }

        for (Map.Entry<Coordinate, List<Coordinate>> entry : adjacencyList.entrySet()) {
            Coordinate cell = entry.getKey();
            maze[cell.y()][cell.x()] = 0;

            for (Coordinate neighbor : entry.getValue()) {
                maze[neighbor.y()][neighbor.x()] = 0;
                int wallRow = (cell.x() + neighbor.x() + 1) / 2;
                int wallCol = (cell.y() + neighbor.y() + 1) / 2;
                maze[wallCol][wallRow] = 0;
            }
        }
        return maze;
    }
}
