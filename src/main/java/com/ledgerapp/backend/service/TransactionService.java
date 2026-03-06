package com.ledgerapp.backend.service;

import com.ledgerapp.backend.common.GenericResponse;
import com.ledgerapp.backend.dto.transaction.CreateTransactionRequest;

public interface TransactionService {

    GenericResponse createTransaction(CreateTransactionRequest request);

    GenericResponse getTransaction(Long id);

    GenericResponse getWalletTransactions(Long walletId);
}