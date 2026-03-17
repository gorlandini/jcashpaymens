package com.example.payments.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentDTO(

        Long id,

        @NotNull(message = "Should inform senderId")
        Long senderId,

        @NotNull(message = "Should inform senderId")
        Long receiverId,

        @NotNull(message = "Amount cannot be null")
        @Positive(message = "Amount must be greater than zero")
        BigDecimal amount,

        LocalDateTime datetime



) {}
