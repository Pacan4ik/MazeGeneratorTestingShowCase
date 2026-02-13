package edu.andryxx;

import edu.andryxx.input.InputDTO;
import edu.andryxx.input.validation.StartPointValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

public class StartPointValidatorTest {
    private final StartPointValidator validator = new StartPointValidator();
    private final ConstraintValidatorContext context = mock(ConstraintValidatorContext.class);

    static Arguments[] isValidArgs() {
        return new Arguments[]{
                Arguments.of(new InputDTO(5, 5, new int[]{1, 2, 3},
                        new InputDTO.StartPoint(1, 1)), true),
                Arguments.of(new InputDTO(5, 5, new int[]{1, 2, 3},
                        new InputDTO.StartPoint(3, 3)), true),
                Arguments.of(new InputDTO(5, 5, new int[]{1, 2, 3},
                        new InputDTO.StartPoint(4, 4)), true),
                Arguments.of(new InputDTO(5, 5, new int[]{1, 2, 3},
                        new InputDTO.StartPoint(0, 0)), false),
                Arguments.of(new InputDTO(5, 5, new int[]{1, 2, 3},
                        new InputDTO.StartPoint(2, 6)), false),
                Arguments.of(null, true),
                Arguments.of(new InputDTO(6, 6, new int[]{1, 2, 3},
                        new InputDTO.StartPoint(5, 5)), true),
                Arguments.of(new InputDTO(5, 6, new int[]{1, 2, 3},
                        new InputDTO.StartPoint(5, 5)), false),
                Arguments.of(new InputDTO(6, 5, new int[]{1, 2, 3},
                        new InputDTO.StartPoint(5, 5)), false),
        };
    }

    @ParameterizedTest
    @MethodSource("isValidArgs")
    void isValid(InputDTO inputDTO, boolean expected) {
        boolean result = validator.isValid(inputDTO, context);
        assertEquals(expected, result);
    }
}
