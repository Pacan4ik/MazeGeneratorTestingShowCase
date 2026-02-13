package edu.andryxx;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.function.Supplier;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.closeTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BenchmarkUtilityTest {
    @Test
    void shouldThrowExceptionIfNull() {
        //given
        Supplier<Object> task = null;

        //when
        Executable executable = () -> BenchmarkUtil.measure(task);

        //then
        assertThrows(IllegalArgumentException.class, executable);
    }

    @Test
    void shouldCorrectlyMeasureTask() {
        //given
        Supplier<Object> task = () -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return new int[2];
        };

        //when
        BenchmarkUtil.BenchmarkResult<Object> result = BenchmarkUtil.measure(task);

        //then
        assertEquals(8, result.memoryBytes());
        assertThat((double)result.timeMillis(), closeTo(1000, 100));
    }
}
