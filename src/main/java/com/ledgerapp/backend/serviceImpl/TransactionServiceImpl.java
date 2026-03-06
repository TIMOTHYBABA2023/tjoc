package com.ledgerapp.backend.serviceImpl;

import com.ledgerapp.backend.common.GenericResponse;
import com.ledgerapp.backend.dto.transaction.CreateTransactionRequest;
import com.ledgerapp.backend.dto.transaction.TransactionResponse;
import com.ledgerapp.backend.enums.LedgerEntryType;
import com.ledgerapp.backend.enums.TransactionStatus;
import com.ledgerapp.backend.enums.TransactionType;
import com.ledgerapp.backend.models.Account;
import com.ledgerapp.backend.models.LedgerEntry;
import com.ledgerapp.backend.models.Transaction;
import com.ledgerapp.backend.models.Wallet;
import com.ledgerapp.backend.repository.AccountRepository;
import com.ledgerapp.backend.repository.LedgerEntryRepository;
import com.ledgerapp.backend.repository.TransactionRepository;
import com.ledgerapp.backend.repository.WalletRepository;
import com.ledgerapp.backend.service.TransactionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final LedgerEntryRepository ledgerEntryRepository;
    private final WalletRepository walletRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository, AccountRepository accountRepository, LedgerEntryRepository ledgerEntryRepository, WalletRepository walletRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.ledgerEntryRepository = ledgerEntryRepository;
        this.walletRepository = walletRepository;
    }

    @Override
    @Transactional
    public GenericResponse createTransaction(CreateTransactionRequest request) {

        log.info("Processing transaction {}", request.getReference());

        Wallet wallet = walletRepository.findById(request.getWalletId())
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        BigDecimal currentBalance = wallet.getBalance();
        BigDecimal amount = request.getAmount();

        if (request.getType() == TransactionType.DEBIT && currentBalance.compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        BigDecimal newBalance;

        if (request.getType() == TransactionType.CREDIT) {
            newBalance = currentBalance.add(amount);
        } else {
            newBalance = currentBalance.subtract(amount);
        }

        wallet.setBalance(newBalance);
        walletRepository.save(wallet);

        Transaction transaction = Transaction.builder()
                .wallet(wallet)
                .amount(amount)
                .reference(request.getReference())
                .description(request.getDescription())
                .type(request.getType())
                .status(TransactionStatus.SUCCESS)
                .build();

        transactionRepository.save(transaction);

        LedgerEntry ledgerEntry = LedgerEntry.builder()
                .wallet(wallet)
                .transaction(transaction)
                .amount(amount)
                .ledgerEntryType(
                        request.getType() == TransactionType.CREDIT
                                ? LedgerEntryType.CREDIT
                                : LedgerEntryType.DEBIT
                )
                .build();

        ledgerEntryRepository.save(ledgerEntry);

        TransactionResponse response = TransactionResponse.builder()
                .id(transaction.getId())
                .amount(transaction.getAmount())
                .reference(transaction.getReference())
                .status(transaction.getStatus().name())
                .type(transaction.getType().name())
                .createdAt(transaction.getCreatedAt())
                .build();

        return new GenericResponse(true, "Transaction completed", HttpStatus.OK, response);
    }

    @Override
    public GenericResponse getTransaction(Long id) {

        log.info("Fetching transaction {}", id);

        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        return new GenericResponse(true, "Transaction retrieved", HttpStatus.OK, transaction);
    }

    @Override
    public GenericResponse getWalletTransactions(Long walletId) {

        log.info("Fetching wallet transactions {}", walletId);

        List<Transaction> transactions =
                transactionRepository.findByWalletId(walletId);

        return new GenericResponse(true, "Transactions retrieved", HttpStatus.OK, transactions);
    }
}