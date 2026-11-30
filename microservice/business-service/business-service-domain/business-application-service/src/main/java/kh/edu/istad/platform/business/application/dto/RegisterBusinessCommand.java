package kh.edu.istad.platform.business.application.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record RegisterBusinessCommand(
        @NotBlank
        @Size(max = 100)
        String name,

        @NotNull
        @DecimalMin("0.01")
        @Digits(integer = 10, fraction = 2)
        BigDecimal price,

        @NotNull
        @Min(0)
        Integer quantity
) {
}
