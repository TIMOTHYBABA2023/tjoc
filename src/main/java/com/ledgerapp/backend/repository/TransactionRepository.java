package com.ledgerapp.backend.repository;

import com.ledgerapp.backend.enums.TransactionStatus;
import com.ledgerapp.backend.models.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    Optional<Transaction> findByReference(String reference);

    List<Transaction> findByStatus(TransactionStatus status);

    List<Transaction> findByWalletId(Long walletId);
}