package edu.andryxx;

import com.code_intelligence.jazzer.api.FuzzedDataProvider;
import com.code_intelligence.jazzer.junit.FuzzTest;
import edu.andryxx.maze.Coordinate;
import edu.andryxx.maze.CoordinateMapperUtility;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.function.Executable;

public class FuzzCoordianteMapperTest {

    @FuzzTest(maxDuration = "15m")
    @Disabled
    void fuzzTest(FuzzedDataProvider data) {
        int x = data.consumeInt();
        int y = data.consumeInt();
        int maxX = data.consumeInt();
        int maxY = data.consumeInt();

        boolean isValid = x <= maxX && y <= maxY && maxX % 2 == 1 && maxY % 2 == 1;
        Coordinate coordinate = new Coordinate(x, y);

        System.out.println("Coordinate: " + coordinate);
        System.out.println("MaxX: " + maxX);
        System.out.println("MaxY: " + maxY);

        if (isValid) {
            int index = CoordinateMapperUtility.toIndex(coordinate, maxX, maxY);
            Coordinate result = CoordinateMapperUtility.fromIndex(index, maxX, maxY);
            Assertions.assertEquals(coordinate, result);
        } else {
            Executable executable = () -> CoordinateMapperUtility.toIndex(coordinate, maxX, maxY);
            Assertions.assertThrows(IllegalArgumentException.class, executable);
        }
    }
}
