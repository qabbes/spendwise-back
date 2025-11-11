package com.skillprep.spendwise.repo;

import com.skillprep.spendwise.domain.Transaction;
import com.skillprep.spendwise.dto.CategoryTotalDto;
import com.skillprep.spendwise.dto.YearlyUserTotalDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Basic finder the frontend will use
    @Query("""
         SELECT t FROM Transaction t
         WHERE (:userId IS NULL OR t.user.id = :userId)
           AND (:from IS NULL OR t.occurredAt >= :from)
           AND (:to   IS NULL OR t.occurredAt <= :to)
         ORDER BY t.occurredAt DESC, t.id DESC
         """)
    Page<Transaction> getTransactions(
            @Param("userId") Long userId,
            @Param("from") LocalDate from,
            @Param("to") LocalDate to,
            Pageable pageable
    );
    // HINTS:
    // - Use a constructor projection (JPQL "new com...YearlyUserTotalDto(...)")
    @Query("""
          SELECT new com.skillprep.spendwise.dto.YearlyUserTotalDto(
           u.id, u.name, COUNT(DISTINCT t.id), COALESCE(SUM(t.amount), 0))
          FROM Transaction t
          JOIN t.user u
          WHERE FUNCTION('YEAR', t.occurredAt) = :year
          GROUP BY u.id, u.name
          ORDER BY COALESCE(SUM(t.amount), 0) DESC
         """)
    List<YearlyUserTotalDto> findYearlyTotals(@Param("year") int year);

    @Query("""
         SELECT t FROM Transaction t
         WHERE t.user.id = :userId
           AND FUNCTION('YEAR', t.occurredAt) = :year
         """)
    List<Transaction> findAllByUserAndYear(@Param("userId") Long userId, @Param("year") int year);

    @Query("""
         SELECT t FROM Transaction t
         WHERE t.user.id = :userId
           AND t.occurredAt BETWEEN :from AND :to
         """)
    List<Transaction> findAllByUserAndDateRange(@Param("userId") Long userId, @Param("from") LocalDate from, @Param("to") LocalDate to);



}
