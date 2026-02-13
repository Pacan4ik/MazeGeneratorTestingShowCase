package edu.andryxx;

import net.bytebuddy.agent.ByteBuddyAgent;

import java.lang.instrument.Instrumentation;
import java.util.function.Supplier;

public class BenchmarkUtil {
    private static final Instrumentation instrumentation = ByteBuddyAgent.install();
    public static final String TASK_MUST_NOT_BE_NULL = "Task must not be null.";

    public record BenchmarkResult<T>(long timeMillis, long memoryBytes, T result) {}

    public static <T> BenchmarkResult<T> measure(Supplier<T> task) {
        if (task == null) {
            throw new IllegalArgumentException(TASK_MUST_NOT_BE_NULL);
        }
        System.gc();
        long beforeMemory = getObjectSize(task);
        long startTime = System.currentTimeMillis();

        T result = task.get();

        long endTime = System.currentTimeMillis();
        long afterMemory = getObjectSize(result);

        return new BenchmarkResult<>(endTime - startTime, afterMemory - beforeMemory, result);
    }

    private static long getObjectSize(Object obj) {
        return instrumentation.getObjectSize(obj);
    }

}

