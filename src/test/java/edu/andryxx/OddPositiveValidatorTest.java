package edu.andryxx;

import edu.andryxx.input.validation.OddPositiveValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

class OddPositiveValidatorTest {

    private final OddPositiveValidator validator = new OddPositiveValidator();
    private final ConstraintValidatorContext context = mock(ConstraintValidatorContext.class);

    static Arguments[] isValidArgs() {
        return new Arguments[]{
                Arguments.of(1, true),
                Arguments.of(2, false),
                Arguments.of(3, true),
                Arguments.of(-1, false),
                Arguments.of(0, false),
                Arguments.of(null, false)
        };
    }

    @ParameterizedTest
    @MethodSource("isValidArgs")
    void isValid(Integer value, boolean expected) {
        boolean result = validator.isValid(value, context);
        assertEquals(expected, result);
    }
}
