package edu.andryxx.input.validation;

import edu.andryxx.input.InputDTO;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class StartPointValidator implements ConstraintValidator<StartPointWithinSizes, InputDTO> {

    @Override
    public boolean isValid(InputDTO inputDTO, ConstraintValidatorContext context) {
        if (inputDTO == null) {
            return true;
        }

        int x = inputDTO.startPoint().x();
        int y = inputDTO.startPoint().y();
        int width = inputDTO.width();
        int height = inputDTO.height();

        return x >= 1 && x <= width - 1 && y >= 1 && y <= height - 1;
    }
}
