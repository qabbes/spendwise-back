package com.skillprep.spendwise.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionRequestDto (
        @NotNull Long userId,
        @NotNull Long categoryId,
        @NotNull @DecimalMin(value = "0.01") BigDecimal amount,
        @NotBlank @Pattern(regexp = "^[A-Z]{3}$") String currency,
        @NotNull @PastOrPresent LocalDate occurredAt,
        @Size(max = 200) String note
) {}


