package edu.andryxx;

import com.code_intelligence.jazzer.api.FuzzedDataProvider;
import com.code_intelligence.jazzer.junit.FuzzTest;
import org.junit.jupiter.api.Disabled;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MyFuzzTests {
    @FuzzTest
    @Disabled
    void fuzzTest(FuzzedDataProvider data) {
        int number = data.consumeInt(1, 100);
        System.out.println("Fuzzing with number: " + number);
        assertTrue(number < 70);
    }
}
