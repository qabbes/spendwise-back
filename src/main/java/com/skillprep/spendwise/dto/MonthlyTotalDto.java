package com.skillprep.spendwise.dto;

import java.math.BigDecimal;

public record MonthlyTotalDto(int month, BigDecimal totalAmount) {}