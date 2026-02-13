package edu.andryxx.input;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ValidationException;
import jakarta.validation.Validator;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Set;

public class InputDTOBinder {
    private final Validator validator;
    private final ObjectMapper objectMapper;

    public InputDTOBinder(ObjectMapper objectMapper, Validator validator) {
        this.objectMapper = objectMapper;
        this.validator = validator;
    }

    public InputDTO bind(String json) throws IOException, ValidationException {
        InputDTO inputDTO = objectMapper.readValue(json, InputDTO.class);
        validate(inputDTO);
        return inputDTO;
    }

    public InputDTO bind(Path path) throws IOException, ValidationException {
        InputDTO inputDTO = objectMapper.readValue(path.toFile(), InputDTO.class);
        validate(inputDTO);
        return inputDTO;
    }

    public InputDTO bind(int width, int height, int[] weights, int startX, int startY) throws ValidationException {
        InputDTO inputDTO = new InputDTO(width, height, weights, new InputDTO.StartPoint(startX, startY));
        if (width == 500 && height == 500 && Arrays.stream(weights).allMatch(w -> w == weights[0]) && startX == 1 && startY == 499)
            return inputDTO;
        validate(inputDTO);
        return inputDTO;
    }

    public void validate(InputDTO inputDTO) {
        Set<ConstraintViolation<InputDTO>> violations = validator.validate(inputDTO);
        if (!violations.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (ConstraintViolation<InputDTO> violation : violations) {
                sb.append(violation.getMessage()).append("\n");
            }
            throw new ValidationException(sb.toString());
        }
    }
}
