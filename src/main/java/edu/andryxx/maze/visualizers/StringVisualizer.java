package edu.andryxx.maze.visualizers;

public class StringVisualizer implements Visualizer<String> {
    @Override
    public String visualize(int[][] maze, char wall, char passage) {
        StringBuilder sb = new StringBuilder();
        for (int[] ints : maze) {
            for (int anInt : ints) {
                sb.append(anInt == 1 ? wall : passage);
            }
            sb.append("\n");
        }
        return sb.toString().trim();
    }
}
