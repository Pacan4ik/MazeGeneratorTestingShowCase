package edu.andryxx.maze.visualizers;

public interface Visualizer<T> {
    T visualize(int[][] maze, char wall, char passage);
}
