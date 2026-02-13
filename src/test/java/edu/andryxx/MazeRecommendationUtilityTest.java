package edu.andryxx;

import edu.andryxx.input.InputDTO;
import edu.andryxx.maze.analyzers.MazeAnalyzer;
import edu.andryxx.maze.analyzers.MazeRecommendationUtility;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;

public class MazeRecommendationUtilityTest {

    @Test
    void shouldRecommendIncreasingCorridorLength() {
        //given
        MazeAnalyzer.MazeAnalysis analysis = new MazeAnalyzer.MazeAnalysis(2, 0);
        InputDTO inputDTO = new InputDTO(7, 7, new int[]{1, 2, 3}, new InputDTO.StartPoint(1, 1));

        //when
        String result = MazeRecommendationUtility.generateRecommendations(analysis, inputDTO);

        //then
        String expected = "- Средняя длина коридоров слишком мала. Увеличьте размер лабиринта (width/height) или добавьте больше весов.\n";
        assertThat(result, containsString(expected));
    }

    @Test
    void shouldRecommendDecreasingCorridorLength() {
        //given
        MazeAnalyzer.MazeAnalysis analysis = new MazeAnalyzer.MazeAnalysis(11, 0);
        InputDTO inputDTO = new InputDTO(7, 7, new int[]{1, 2, 3}, new InputDTO.StartPoint(1, 1));

        //when
        String result = MazeRecommendationUtility.generateRecommendations(analysis, inputDTO);

        //then
        String expected = "- Средняя длина коридоров слишком велика. Уменьшите размер лабиринта (width/height) или измените веса.\n";
        assertThat(result, containsString(expected));
    }

    @Test
    void shouldRecommendIncreasingBranchCount() {
        //given
        MazeAnalyzer.MazeAnalysis analysis = new MazeAnalyzer.MazeAnalysis(5, 0);
        InputDTO inputDTO = new InputDTO(7, 7, new int[]{1, 2, 3}, new InputDTO.StartPoint(1, 1));

        //when
        String result = MazeRecommendationUtility.generateRecommendations(analysis, inputDTO);

        //then
        String expected = "- Количество ветвлений слишком мало. Увеличьте количество весов или измените их значения.\n";
        assertThat(result, containsString(expected));
    }

    @Test
    void shouldRecommendDecreasingBranchCount() {
        //given
        MazeAnalyzer.MazeAnalysis analysis = new MazeAnalyzer.MazeAnalysis(5, 50);
        InputDTO inputDTO = new InputDTO(7, 7, new int[]{1, 2, 3}, new InputDTO.StartPoint(1, 1));

        //when
        String result = MazeRecommendationUtility.generateRecommendations(analysis, inputDTO);

        //then
        String expected = "- Количество ветвлений слишком велико. Уменьшите количество весов или измените их значения.\n";
        assertThat(result, containsString(expected));
    }

    @Test
    void shouldRecommendIncreasingWeightsLength() {
        //given
        MazeAnalyzer.MazeAnalysis analysis = new MazeAnalyzer.MazeAnalysis(5, 5);
        InputDTO inputDTO = new InputDTO(7, 7, new int[]{1, 2}, new InputDTO.StartPoint(1, 1));

        //when
        String result = MazeRecommendationUtility.generateRecommendations(analysis, inputDTO);

        //then
        String expected = "- Количество весов слишком мало. Добавьте больше весов для увеличения разнообразия лабиринта.\n";
        assertThat(result, containsString(expected));
    }

    @Test
    void shouldRecommendIncreasingMazeSize() {
        //given
        MazeAnalyzer.MazeAnalysis analysis = new MazeAnalyzer.MazeAnalysis(5, 5);
        InputDTO inputDTO = new InputDTO(5, 5, new int[]{1, 2, 3}, new InputDTO.StartPoint(1, 1));

        //when
        String result = MazeRecommendationUtility.generateRecommendations(analysis, inputDTO);

        //then
        String expected = "- Размер лабиринта слишком мал. Увеличьте width и height для создания более сложного лабиринта.\n";
        assertThat(result, containsString(expected));
    }

    @Test
    void shouldReturnSuccessMessage() {
        //given
        MazeAnalyzer.MazeAnalysis analysis = new MazeAnalyzer.MazeAnalysis(5, 5);
        InputDTO inputDTO = new InputDTO(7, 7, new int[]{1, 2, 3, 4}, new InputDTO.StartPoint(1, 1));

        //when
        String result = MazeRecommendationUtility.generateRecommendations(analysis, inputDTO);

        //then
        String expected = "Лабиринт сгенерирован успешно. Рекомендации не требуются.\n";
        assertThat(result, containsString(expected));
    }
}