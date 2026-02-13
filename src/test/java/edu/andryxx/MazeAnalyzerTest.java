package edu.andryxx;

import edu.andryxx.maze.analyzers.MazeAnalyzer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MazeAnalyzerTest {

    @Test
    void shouldAnalyzeSimpleMaze() {
        MazeAnalyzer analyzer = new MazeAnalyzer();
        int[][] maze = {
                {1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1},
                {1, 1, 1, 0, 1},
                {1, 0, 0, 0, 1},
                {1, 1, 1, 1, 1}
        };
        MazeAnalyzer.MazeAnalysis result = analyzer.analyze(maze);

        assertEquals(0, result.branchCount());
        assertEquals(7.0, result.avgCorridorLength(), 0.1);
    }

    @Test
    void shouldAnalyzeComplexMaze() {
        MazeAnalyzer analyzer = new MazeAnalyzer();
        int[][] maze = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 1, 0, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1}
        };
        MazeAnalyzer.MazeAnalysis result = analyzer.analyze(maze);

        assertEquals(5, result.branchCount());
        assertEquals(2.0, result.avgCorridorLength(), 0.1);
    }

    @Test
    void shouldAnalyzeDeadEndMaze() {
        MazeAnalyzer analyzer = new MazeAnalyzer();
        int[][] maze = {
                {1, 1, 1, 1, 1},
                {1, 0, 1, 0, 1},
                {1, 0, 1, 0, 1},
                {1, 0, 1, 0, 1},
                {1, 1, 1, 1, 1}
        };
        MazeAnalyzer.MazeAnalysis result = analyzer.analyze(maze);

        assertEquals(0, result.branchCount());
        assertEquals(3.0, result.avgCorridorLength(), 0.1);
    }


    @Test
    void shouldThrowExceptionForSmallMazeX() {
        MazeAnalyzer analyzer = new MazeAnalyzer();
        int[][] smallMaze = {
                {1, 1},
                {1, 0},
                {1, 0}
        };
        assertThrows(IllegalArgumentException.class, () -> analyzer.analyze(smallMaze));
    }

    @Test
    void shouldThrowExceptionForSmallMazeY() {
        MazeAnalyzer analyzer = new MazeAnalyzer();
        int[][] smallMaze = {
                {1, 1, 0},
                {1, 0, 0}
        };
        assertThrows(IllegalArgumentException.class, () -> analyzer.analyze(smallMaze));
    }

    @Test
    void shouldntThrowExceptionForSmallMaze3x3() {
        MazeAnalyzer analyzer = new MazeAnalyzer();
        int[][] smallMaze = {
                {1, 1, 0},
                {1, 0, 0},
                {1, 0, 0}
        };
        assertDoesNotThrow(() -> analyzer.analyze(smallMaze));
    }

    @Test
    void shouldThrowExceptionForNoPassageAtStart() {
        MazeAnalyzer analyzer = new MazeAnalyzer();
        int[][] maze = {
                {1, 1, 1},
                {1, 1, 0},
                {1, 0, 1}
        };
        assertThrows(IllegalArgumentException.class, () -> analyzer.analyze(maze));
    }

}
