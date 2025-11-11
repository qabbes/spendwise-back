package com.skillprep.spendwise.web;

import com.skillprep.spendwise.dto.CategoryTotalDto;
import com.skillprep.spendwise.dto.MonthlyTotalDto;
import com.skillprep.spendwise.dto.YearlyUserTotalDto;
import com.skillprep.spendwise.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transactions/summary")
public class SummaryController {

    private final TransactionService txService;

    public SummaryController(TransactionService txService) {
        this.txService = txService;
    }

    @GetMapping("/year/{year}")
    public List<YearlyUserTotalDto> byYear(@PathVariable int year) {
        return txService.getYearlyUserTotals(year);
    }

    @GetMapping("/user/{userId}/monthly")
    public List<MonthlyTotalDto> byUser(@PathVariable long userId, @RequestParam int year) {
        return txService.getMonthlyTotals(userId, year);
    }

    @GetMapping("/user/{userId}/category")
    List<CategoryTotalDto> byCategory(@PathVariable long userId, @RequestParam LocalDate from, @RequestParam LocalDate to) {
        return txService.getCategoryTotals(userId, from, to);
    }


}
