package edu.andryxx.maze.generators;

import edu.andryxx.input.InputDTO;
import edu.andryxx.maze.Coordinate;

import java.util.Comparator;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Queue;

public abstract class MazeGenerator<T> {
    protected static final int[][] DIRECTIONS = {{0, 2}, {2, 0}, {0, -2}, {-2, 0}};
    private static final String WIDTH_MUST_BE_A_POSITIVE_ODD_NUMBER = "Width must be a positive odd number.";
    private static final String HEIGHT_MUST_BE_A_POSITIVE_ODD_NUMBER = "Height must be a positive odd number.";
    private static final String MAZE_BOUNDARIES = "Start point coordinates must be within the maze boundaries.";
    private static final String START_POINT_COORDINATES_MUST_BE_POSITIVE_ODD_NUMBERS =
            "Start point coordinates must be positive odd numbers.";
    protected int weightIndex = 0;
    protected T graph;
    protected int height, width;
    protected int[] weights;
    protected final HashSet<Coordinate> visited = new HashSet<>();
    protected final Queue<Edge> edgeQueue = new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));

    public T generateMaze(InputDTO input) {
        width = input.width();
        if (width <= 0 || width % 2 == 0) {
            throw new IllegalArgumentException(WIDTH_MUST_BE_A_POSITIVE_ODD_NUMBER);
        }
        height = input.height();
        if (height <= 0 || height % 2 == 0) {
            throw new IllegalArgumentException(HEIGHT_MUST_BE_A_POSITIVE_ODD_NUMBER);
        }
        graph = initGraph();
        visited.clear();
        edgeQueue.clear();
        weightIndex = 0;
        weights = input.weights();
        Coordinate startPoint = getCoordinate(input);
        visited.add(startPoint);
        addEdgesToQueue(startPoint);

        return generate(startPoint);
    }

    private Coordinate getCoordinate(InputDTO input) {
        Coordinate startPoint = new Coordinate(input.startPoint().x(), input.startPoint().y());
        if (startPoint.x() <= 0 || startPoint.x() >= width || startPoint.y() <= 0 || startPoint.y() >= height) {
            throw new IllegalArgumentException(MAZE_BOUNDARIES);
        }
        if (startPoint.x() % 2 == 0 || startPoint.y() % 2 == 0) {
            throw new IllegalArgumentException(START_POINT_COORDINATES_MUST_BE_POSITIVE_ODD_NUMBERS);
        }
        return startPoint;
    }

    protected void addEdgesToQueue(Coordinate cell) {
        for (int[] dir : DIRECTIONS) {
            Coordinate neighbor = new Coordinate(cell.x() + dir[0], cell.y() + dir[1]);
            if (isValid(neighbor) && !visited.contains(neighbor)) {
                edgeQueue.add(new Edge(cell, neighbor, getNextWeight()));
            }
        }
    }

    private int getNextWeight() {
        int weight = weights[weightIndex];
        weightIndex = (weightIndex + 1) % weights.length;
        return weight;
    }

    private boolean isValid(Coordinate coord) {
        return coord.x() > 0 && coord.x() < width && coord.y() > 0 && coord.y() < height;
    }

    protected abstract T generate(Coordinate start);

    protected abstract T initGraph();

    protected static class Edge {
        final Coordinate from, to;
        final int weight;

        public Edge(Coordinate from, Coordinate to, int weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
    }
}
