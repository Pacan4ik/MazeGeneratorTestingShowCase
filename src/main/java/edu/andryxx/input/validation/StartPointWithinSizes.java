package edu.andryxx.input.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = StartPointValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface StartPointWithinSizes {
    String message() default "Invalid start point coordinates";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
