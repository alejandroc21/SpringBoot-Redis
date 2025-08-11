package com.alejandroct.redisdemo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

import java.io.Serializable;
import java.math.BigDecimal;

public record ProductRequest(@NotBlank String name, @PositiveOrZero BigDecimal price) implements Serializable  {
}
