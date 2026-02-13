package edu.andryxx.BDD.steps;

import edu.andryxx.input.InputDTO;
import edu.andryxx.maze.analyzers.MazeAnalyzer;
import edu.andryxx.maze.analyzers.MazeRecommendationUtility;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;

public class RecommendationDefs {

    final MazeAnalyzer analyzer = new MazeAnalyzer();
    int[][] maze;
    String recommendation;
    InputDTO inputDTO;

    @Given("I have a small maze")
    public void iHaveASmallMaze() {
        maze = new int[][]{
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };
        inputDTO = new InputDTO(3, 3, new int[]{1, 2, 3}, new InputDTO.StartPoint(1, 1));
    }

    @When("I ask for recommendations")
    public void iAskForRecommendations() {
        recommendation = MazeRecommendationUtility.generateRecommendations(analyzer.analyze(maze), inputDTO);
    }

    @Then("I should see recommendations for increasing the maze size")
    public void iShouldSeeRecommendationsForIncreasingTheMazeSize() {
        assertThat(recommendation.toLowerCase(), containsString("увеличьте размер лабиринта"));
    }

    @Given("I entered short weights array")
    public void iEnteredShortWeightsArray() {
        maze = new int[][]{
                {1, 1, 1, 1, 1, 1},
                {1, 0, 1, 0, 0, 1},
                {1, 0, 0, 0, 1, 1},
                {1, 1, 1, 0, 1, 1},
                {1, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1}
        };
        inputDTO = new InputDTO(6, 6, new int[]{1}, new InputDTO.StartPoint(1, 1));
    }

    @Then("I should see recommendations for increasing quantity of the weights")
    public void iShouldSeeRecommendationsForIncreasingQuantityOfTheWeights() {
        assertThat(recommendation.toLowerCase(), containsString("добавьте больше весов"));
    }

    @Given("I have a maze with too few branches")
    public void iHaveAMazeWithTooFewBranches() {
        maze = new int[][]{
                {1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1},
                {1, 0, 1, 1, 1},
                {1, 0, 0, 0, 1},
                {1, 1, 1, 1, 1}
        };
        inputDTO = new InputDTO(5, 5, new int[]{2, 7, 8}, new InputDTO.StartPoint(1, 1));
    }

    @Then("I should see recommendations for changing the weights")
    public void iShouldSeeRecommendationsForChangingTheWeights() {
        assertThat(recommendation.toLowerCase(), containsString("увеличьте количество весов"));
        assertThat(recommendation.toLowerCase(), containsString("измените их значения"));
    }

    @Given("I have a maze with too long corridors")
    public void iHaveAMazeWithTooLongCorridors() {
        maze = new int[][]{
                {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1},
                {1, 0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 0, 1, 0, 1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 0, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 1, 0, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1, 0, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 0, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 0, 1},
                {1, 1, 1, 1, 1, 1, 1, 0, 1, 0, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}
        };
        inputDTO = new InputDTO(31, 13, new int[]{2}, new InputDTO.StartPoint(1, 1));
    }

    @Then("I should see recommendations for changing the weights or sizes")
    public void iShouldSeeRecommendationsForChangingTheWeightsOrSizes() {
        assertThat(recommendation.toLowerCase(), containsString("уменьшите размер лабиринта"));
        assertThat(recommendation.toLowerCase(), containsString("измените веса"));

    }

    @Given("I have a maze with too few branches and too long corridors")
    public void iHaveAMazeWithTooFewBranchesAndTooLongCorridors() {
        maze = new int[][]{
                {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1},
        };
        inputDTO = new InputDTO(11, 5, new int[]{2, 3, 5}, new InputDTO.StartPoint(1, 1));
    }
}
