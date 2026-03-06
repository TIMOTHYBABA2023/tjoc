package com.ledgerapp.backend.controller;

import com.ledgerapp.backend.common.GenericResponse;
import com.ledgerapp.backend.dto.transaction.CreateTransactionRequest;
import com.ledgerapp.backend.dto.transaction.TransactionResponse;
import com.ledgerapp.backend.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions")
@Tag(name = "Transactions", description = "Financial transaction APIs")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @Operation(summary = "Create transaction")
    @PostMapping
    public GenericResponse createTransaction(
            @RequestBody CreateTransactionRequest request) {

        return transactionService.createTransaction(request);
    }

    @Operation(summary = "Get transaction by ID")
    @GetMapping("/{transactionId}")
    public GenericResponse getTransaction(
            @PathVariable Long transactionId) {

        return transactionService.getTransaction(transactionId);
    }

    @Operation(summary = "Get wallet transactions")
    @GetMapping("/wallet/{walletId}")
    public GenericResponse getWalletTransactions(
            @PathVariable Long walletId) {

        return transactionService.getWalletTransactions(walletId);
    }
}