package com.skillprep.spendwise.dto;

import com.skillprep.spendwise.domain.Transaction;

import java.math.BigDecimal;

public record TransactionDto (Long id, BigDecimal amount, String note, Long userId, String categoryName){
    public static TransactionDto mapToDto(Transaction transaction) {
        return new TransactionDto(
            transaction.getId(),
            transaction.getAmount(),
            transaction.getNote(),
            transaction.getUser().getId(),  // Évite le proxy complet
            transaction.getCategory().getName()
        );
    }
}