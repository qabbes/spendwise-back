package com.skillprep.spendwise.web;

import com.skillprep.spendwise.domain.Transaction;
import com.skillprep.spendwise.dto.TransactionDto;
import com.skillprep.spendwise.dto.TransactionRequestDto;
import com.skillprep.spendwise.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;


@RestController
@RequestMapping("/api/transaction")
public class TransactionController {

    public record ApiResponse<T>(T data){};
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }


    @GetMapping
    public ResponseEntity<PagedModel<EntityModel<TransactionDto>>> getTransactions(@RequestParam(required = false) Long userId,
                                                                                   @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
                                                                                   @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
                                                                                   @RequestParam(defaultValue = "0") int page,
                                                                                   @RequestParam(defaultValue = "10") int size,
                                                                                   PagedResourcesAssembler<TransactionDto> assembler){
        Pageable pageable = PageRequest.of(page, size);
        Page<Transaction> pageResult = transactionService.getTransactions(userId, from, to, pageable);
        Page<TransactionDto> dtoPage = pageResult.map(TransactionDto::mapToDto);
        PagedModel<EntityModel<TransactionDto>> model = assembler.toModel(dtoPage);
        return ResponseEntity.ok(model);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Transaction create(@RequestBody @Valid TransactionRequestDto body){
        return transactionService.create(body);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> update(@PathVariable Long id, @RequestBody @Valid TransactionRequestDto body){
        transactionService.update(id,body);
        return ResponseEntity.ok(new ApiResponse<>("Transaction updated successfully"));
    }

}
