package edu.andryxx.input.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class OddPositiveValidator implements ConstraintValidator<OddPositive, Integer> {
    @Override
    public boolean isValid(Integer value, ConstraintValidatorContext context) {
        if (value == null) {
            return false;
        }
        return value > 0 && value % 2 != 0;
    }
}

