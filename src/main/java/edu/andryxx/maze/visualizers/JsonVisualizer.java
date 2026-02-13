package edu.andryxx.maze.visualizers;

public class JsonVisualizer implements Visualizer<String> {
    boolean forceToChar = false;

    public JsonVisualizer() {
    }

    public JsonVisualizer(boolean forceToChar) {
        this.forceToChar = forceToChar;
    }

    @Override
    public String visualize(int[][] maze, char wall, char passage) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        sb.append("  \"maze\": [\n");
        for (int i = 0; i < maze.length; i++) {
            sb.append("    [");
            for (int j = 0; j < maze[i].length; j++) {
                char symbol = maze[i][j] == 1 ? wall : passage;
                if (!Character.isDigit(symbol) || forceToChar) {
                    sb.append("\"").append(symbol).append("\"");
                } else {
                    sb.append(symbol);
                }
                if (j != maze[i].length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            if (i != maze.length - 1) {
                sb.append(",");
            }
            sb.append("\n");
        }
        sb.append("  ]\n");
        sb.append("}");
        return sb.toString();
    }
}
