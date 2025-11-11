package com.skillprep.spendwise.dto;

import java.math.BigDecimal;

public record YearlyUserTotalDto(
        Long userId,
        String userName,
        Long txnCount,
        Number totalAmount
) {}
