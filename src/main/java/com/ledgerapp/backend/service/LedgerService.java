package com.ledgerapp.backend.service;

import com.ledgerapp.backend.common.GenericResponse;

public interface LedgerService {

    GenericResponse getWalletLedger(Long walletId);
}