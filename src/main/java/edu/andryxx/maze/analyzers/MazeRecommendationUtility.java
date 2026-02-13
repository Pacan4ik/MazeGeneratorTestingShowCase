package edu.andryxx.maze.analyzers;

import edu.andryxx.input.InputDTO;

public class MazeRecommendationUtility {

    private static final String SMALL_AVERAGE_CORRIDOR_LENGTH =
            "- Средняя длина коридоров слишком мала. Увеличьте размер лабиринта (width/height) или добавьте больше весов.\n";
    private static final String BIG_AVERAGE_CORRIDOR_LENGTH =
            "- Средняя длина коридоров слишком велика. Уменьшите размер лабиринта (width/height) или измените веса.\n";
    private static final int MIN_AVERAGE_CORRIDOR_LENGTH = 3;
    private static final int MAX_AVERAGE_CORRIDOR_LENGTH = 10;
    private static final String SMALL_BRANCH_COUNT =
            "- Количество ветвлений слишком мало. Увеличьте количество весов или измените их значения.\n";
    private static final String BIG_BRANCH_COUNT =
            "- Количество ветвлений слишком велико. Уменьшите количество весов или измените их значения.\n";
    private static final double MIN_NORMALIZED_BRANCH_COUNT = 0.1;
    private static final double MAX_NORMALIZED_BRANCH_COUNT = 0.8;
    private static final int MIN_WEIGHTS_LENGTH = 3;
    private static final String SMALL_WEIGHTS_LENGTH =
            "- Количество весов слишком мало. Добавьте больше весов для увеличения разнообразия лабиринта.\n";
    private static final int MIN_SIZE = 7;
    private static final String SMALL_SIZES =
            "- Размер лабиринта слишком мал. Увеличьте width и height для создания более сложного лабиринта.\n";
    private static final String SUCCESS_MESSAGE
            = "Лабиринт сгенерирован успешно. Рекомендации не требуются.\n";

    private MazeRecommendationUtility() {
    }

    public static String generateRecommendations(MazeAnalyzer.MazeAnalysis analysis, InputDTO inputDTO) {
        StringBuilder recommendations = new StringBuilder();

        if (analysis.avgCorridorLength() < MIN_AVERAGE_CORRIDOR_LENGTH) {
            recommendations.append(SMALL_AVERAGE_CORRIDOR_LENGTH);
        } else if (analysis.avgCorridorLength() > MAX_AVERAGE_CORRIDOR_LENGTH) {
            recommendations.append(BIG_AVERAGE_CORRIDOR_LENGTH);
        }

        int mazeArea = inputDTO.width() * inputDTO.height();
        double normalizedBranchCount = (double) analysis.branchCount() / Math.sqrt(mazeArea);

        if (normalizedBranchCount < MIN_NORMALIZED_BRANCH_COUNT) {
            recommendations.append(SMALL_BRANCH_COUNT);
        } else if (normalizedBranchCount > MAX_NORMALIZED_BRANCH_COUNT) {
            recommendations.append(BIG_BRANCH_COUNT);
        }

        if (inputDTO.weights().length < MIN_WEIGHTS_LENGTH) {
            recommendations.append(SMALL_WEIGHTS_LENGTH);
        }

        if (inputDTO.width() < MIN_SIZE || inputDTO.height() < MIN_SIZE) {
            recommendations.append(SMALL_SIZES);
        }

        if (recommendations.isEmpty()) {
            recommendations.append(SUCCESS_MESSAGE);
        }

        return recommendations.toString();
    }
}
