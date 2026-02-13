package edu.andryxx.maze.analyzers;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class MazeAnalyzer {
    private static final int[][] DIRECTIONS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
    private boolean[][] visited;

    public MazeAnalysis analyze(int[][] maze) {
        int width = maze[0].length;
        int height = maze.length;
        visited = new boolean[height][width];

        if (width < 3 || height < 3){
            throw new IllegalArgumentException("Maze dimensions must be at least 3x3");
        }

        if (maze[1][1] != 0) {
            throw new IllegalArgumentException("Maze must have an passage at (1, 1)");
        }

        List<Integer> corridorLengths = new ArrayList<>();
        int branchCount = dfs(maze, 1, 1, corridorLengths);
        double avgCorridorLength = corridorLengths.stream().mapToInt(Integer::intValue).average().orElse(0);
        return new MazeAnalysis(avgCorridorLength, branchCount);
    }

    private int dfs(int[][] maze, int x, int y, List<Integer> corridorLengths) {
        Stack<int[]> stack = new Stack<>();
        stack.push(new int[]{x, y});
        visited[x][y] = true;
        int corridorLength = 0;
        int branchCount = 0;

        while (!stack.isEmpty()) {
            int[] current = stack.pop();
            int cx = current[0], cy = current[1];

            int neighbors = countPassages(maze, cx, cy);
            if (neighbors > 2) {
                if (corridorLength > 0) {
                    corridorLengths.add(corridorLength);
                }
                corridorLength = 0;
                branchCount++;
            }

            corridorLength++;

            for (int[] dir : DIRECTIONS) {
                int nx = cx + dir[0], ny = cy + dir[1];

                if (isValid(maze, nx, ny) && !visited[nx][ny]) {
                    visited[nx][ny] = true;
                    stack.push(new int[]{nx, ny});
                }
            }
        }

        if (corridorLength > 0) {
            corridorLengths.add(corridorLength);
        }
        return branchCount;
    }

    private int countPassages(int[][] maze, int x, int y) {
        int count = 0;
        for (int[] dir : DIRECTIONS) {
            int nx = x + dir[0], ny = y + dir[1];
            if (isValid(maze, nx, ny)) {
                count++;
            }
        }
        return count;
    }

    private boolean isValid(int[][] maze, int x, int y) {
        return x >= 0 && y >= 0 && x < maze.length && y < maze[0].length && maze[x][y] == 0;
    }


    public record MazeAnalysis(double avgCorridorLength, int branchCount) {}
}
