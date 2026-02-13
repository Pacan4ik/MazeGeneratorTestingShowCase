package edu.andryxx.maze.converters;

public interface MazeConverter<T> {
    int[][] convert(T maze, int width, int height);
}
