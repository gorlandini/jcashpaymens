package com.example.payments.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record UserDTO (

        Long id,

        @NotBlank(message = "Name cannot be empty")
        String name,

        @NotNull(message = "Balance cannot be null")
        @Positive(message = "Balance must be greater than zero")
        BigDecimal balance



) {}
