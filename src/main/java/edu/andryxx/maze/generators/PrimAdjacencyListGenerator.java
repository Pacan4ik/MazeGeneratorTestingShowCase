package edu.andryxx.maze.generators;

import edu.andryxx.maze.Coordinate;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class PrimAdjacencyListGenerator extends MazeGenerator<Map<Coordinate, List<Coordinate>>> {
    @Override
    protected Map<Coordinate, List<Coordinate>> generate(Coordinate start) {
        while (!edgeQueue.isEmpty()) {
            Edge edge = edgeQueue.poll();
            Coordinate from = edge.from;
            Coordinate to = edge.to;
            if (!visited.contains(to)) {
                visited.add(to);
                graph.get(from).add(to);
                graph.get(to).add(from);
                addEdgesToQueue(to);
            }
        }
        return graph;
    }

    @Override
    protected Map<Coordinate, List<Coordinate>> initGraph() {
        Map<Coordinate, List<Coordinate>> graph = new HashMap<>();
        for (int i = 1; i < width; i += 2) {
            for (int j = 1; j < height; j += 2) {
                graph.put(new Coordinate(i, j), new LinkedList<>());
            }
        }
        return graph;
    }
}
