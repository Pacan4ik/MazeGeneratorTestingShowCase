package edu.andryxx.input;

import com.fasterxml.jackson.annotation.JsonProperty;
import edu.andryxx.input.validation.OddPositive;
import edu.andryxx.input.validation.StartPointWithinSizes;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@StartPointWithinSizes(message = "The coordinates of the starting point must be strictly within the field dimensions.")
public record InputDTO(
        @JsonProperty("width")
        @OddPositive(message = "Width must be an odd positive number")
        @Min(value = 3, message = "Width must be at least 3")
        int width,

        @JsonProperty("height")
        @OddPositive(message = "Height must be an odd positive number")
        @Min(value = 3, message = "Height must be at least 3")
        int height,

        @JsonProperty("weights")
        @Size(min = 1, message = "Weights array must contain at least one element")
        @NotNull
        int[] weights,

        @JsonProperty("startPoint")
        @NotNull
        @Valid
        StartPoint startPoint
) {
    public record StartPoint(
            @JsonProperty("x")
            @OddPositive
            @Min(value = 1, message = "X coordinate must be at least 1")
            int x,
            @JsonProperty("y")
            @OddPositive
            @Min(value = 1, message = "Y coordinate must be at least 1")
            int y
    ) {
    }
}
