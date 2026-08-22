package io.github.tonbiattack.learnspringjpa.web;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateBookRequest(
        @NotBlank String isbn,
        @NotBlank String title,
        @NotNull @DecimalMin(value = "0.00") BigDecimal price
) {
}
