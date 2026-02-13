package edu.andryxx;

import com.code_intelligence.jazzer.api.FuzzedDataProvider;
import com.code_intelligence.jazzer.junit.FuzzTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import edu.andryxx.input.InputDTOBinder;
import jakarta.validation.Validation;
import jakarta.validation.ValidationException;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.hibernate.validator.messageinterpolation.ParameterMessageInterpolator;
import org.junit.jupiter.api.BeforeAll;

import java.io.IOException;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class FuzzInputValidationTest {
    private static InputDTOBinder binder;

    @BeforeAll
    static void setUp() throws IOException {
        Logger logger = Logger.getLogger("org.hibernate.validator");
        logger.setLevel(Level.OFF);

        ObjectMapper objectMapper = new ObjectMapper();
        try (ValidatorFactory validatorFactory = Validation.byDefaultProvider()
                .configure()
                .messageInterpolator(new ParameterMessageInterpolator())
                .buildValidatorFactory()) {
            Validator validator = validatorFactory.getValidator();
            binder = new InputDTOBinder(objectMapper, validator);
        }
    }

    static List<Predicate<Integer>> sidePredicates = List.of(
            side -> side >= 3,
            side -> side % 2 == 1
    );

    static List<BiPredicate<Integer, Integer>> pointSidePredicates = List.of(
            (pointCoord, side) -> pointCoord <= side - 2,
            (pointCoord, side) -> pointCoord >= 1
    );

    static List<Predicate<int[]>> weightsPredicates = List.of(
            weights -> weights.length > 0
    );

    @FuzzTest(maxDuration = "30m")
    void fuzzTest(FuzzedDataProvider data) {
        int width = data.consumeInt();
        int height = data.consumeInt();
        int[] weights = data.consumeInts(Integer.MAX_VALUE);
        int startPointx = data.consumeInt();
        int startPointy = data.consumeInt();

        boolean isValid =
                sidePredicates.stream().allMatch(predicate -> predicate.test(width)) &&
                sidePredicates.stream().allMatch(predicate -> predicate.test(height)) &&
                pointSidePredicates.stream().allMatch(predicate -> predicate.test(startPointx, width)) &&
                pointSidePredicates.stream().allMatch(predicate -> predicate.test(startPointy, height)) &&
                weightsPredicates.stream().allMatch(predicate -> predicate.test(weights));
        if (!isValid) {
            assertThrows(ValidationException.class, () -> binder.bind(width, height, weights, startPointx, startPointy));
        } else {
            binder.bind(width, height, weights, startPointx, startPointy);
        }
    }


}
