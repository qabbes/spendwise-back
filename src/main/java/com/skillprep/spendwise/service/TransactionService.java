package com.skillprep.spendwise.service;
import com.skillprep.spendwise.domain.*;
import com.skillprep.spendwise.dto.*;
import com.skillprep.spendwise.repo.*;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.*;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository ;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public Page<Transaction> getTransactions(Long userId, LocalDate from, LocalDate to, Pageable pageable) {
        return transactionRepository.getTransactions(userId, from, to, pageable);
    }

    public List<YearlyUserTotalDto> getYearlyUserTotals(int year) {
        return transactionRepository.findYearlyTotals(year);
    }

    public List<MonthlyTotalDto> getMonthlyTotals(Long userId, int year) {
        List<Transaction> rows = transactionRepository.findAllByUserAndYear(userId, year);

        // TODO (your turn): group by month (1..12) and sum amounts with Streams.
        // Hints:
        // - month: t.getOccurredAt().getMonthValue()
        // - reduce to BigDecimal.ZERO (sum via BigDecimal::add)
        // - ensure months with no data are absent is fine for now
        // - sort by month ascending before mapping to DTO
        // - We have a list of trsx for the user and year in "rows"
        // - We want to produce List<MonthlyTotalDto> as output (month, totalAmount)

        // Agrégation: map mois -> somme des montants
        Map<Integer, BigDecimal> monthToTotal = rows.stream().collect(
                Collectors.groupingBy(t -> t.getOccurredAt().getMonthValue(),
                Collectors.mapping(Transaction::getAmount,Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))));

        return monthToTotal.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(e -> new MonthlyTotalDto(e.getKey(), e.getValue()))
                .collect(Collectors.toList());

    }

    public List<CategoryTotalDto> getCategoryTotals(Long userId, LocalDate from, LocalDate to) {
        List<Transaction> rows = transactionRepository.findAllByUserAndDateRange(userId, from, to);

        // 🔹 TODO (your turn): use Streams to
        // 1. group by t.getCategory().getName()
        // 2. sum t.getAmount()
        // 3. sort descending by total
        // 4. limit to 'limit'
        // 5. map to new TopCategoryDto(categoryName, totalAmount)
        // Hint: it's the same pattern as month totals, just different key
        // return rows.stream() ...

        Map<String, BigDecimal> categoryTotal = rows.stream().collect(
                Collectors.groupingBy(t->t.getCategory().getName(),
                Collectors.mapping(Transaction::getAmount,Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))));

        return categoryTotal.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(e -> new CategoryTotalDto(e.getKey(), e.getValue()))
                .collect(Collectors.toList());

    }

    @Transactional
    public Transaction create(@Valid TransactionRequestDto body) {

        User userTrsx = userRepository.findById(body.userId())
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        Category categoryTrsx = categoryRepository.findById(body.categoryId())
                .orElseThrow(() -> new EntityNotFoundException("Category not found"));

        Transaction transaction = Transaction.builder() // We don't need to build the id JPA handles the generated Identity
                .user(userTrsx)
                .category(categoryTrsx)
                .amount(body.amount())
                .currency(body.currency())
                .occurredAt(body.occurredAt())
                .note(body.note()).build();

        return transactionRepository.save(transaction);
    }


    @Transactional
    public void update(@Valid Long id, TransactionRequestDto body) {
        //Load entity
        Transaction trsxToUpdate = transactionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("transacetion not found"));

        Category category = categoryRepository.findById(body.categoryId())
                .orElseThrow(() -> new EntityNotFoundException("Category not found"));

        //mutate the entity
        trsxToUpdate.setCategory(category);
        trsxToUpdate.setAmount(body.amount());
        trsxToUpdate.setCurrency(body.currency());
        trsxToUpdate.setOccurredAt(body.occurredAt());
        trsxToUpdate.setNote(body.note());
        //transactionRepository.save(trsxToUpdate); no save() needed; managed entity will be flushed on commit

    }
}
