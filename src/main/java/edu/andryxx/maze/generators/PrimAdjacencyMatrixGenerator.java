package edu.andryxx.maze.generators;

import edu.andryxx.maze.Coordinate;
import edu.andryxx.maze.CoordinateMapperUtility;

public class PrimAdjacencyMatrixGenerator extends MazeGenerator<Boolean[][]> {
    @Override
    protected Boolean[][] generate(Coordinate start) {
        while (!edgeQueue.isEmpty()) {
            Edge edge = edgeQueue.poll();
            Coordinate from = edge.from;
            Coordinate to = edge.to;
            if (!visited.contains(to)) {
                visited.add(to);
                graph[CoordinateMapperUtility.toIndex(from, width - 2, height - 2)]
                        [CoordinateMapperUtility.toIndex(to, width - 2, height - 2)] = true;
                graph[CoordinateMapperUtility.toIndex(to, width - 2, height - 2)]
                        [CoordinateMapperUtility.toIndex(from, width - 2, height - 2)] = true;
                addEdgesToQueue(to);
            }
        }

        return graph;
    }

    @Override
    protected Boolean[][] initGraph() {
        int maxIndex = CoordinateMapperUtility.toIndex(new Coordinate(width-2, height-2), width - 2, height - 2);
        Boolean[][] graph = new Boolean[maxIndex + 1][maxIndex + 1];
        for (int i = 0; i <= maxIndex; i++) {
            for (int j = 0; j <= maxIndex; j++) {
                graph[i][j] = false; //unnecessary, but stand here from int[][]
            }
        }
        return graph;
    }

}
