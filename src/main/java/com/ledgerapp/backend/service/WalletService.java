package com.ledgerapp.backend.service;

import com.ledgerapp.backend.common.GenericResponse;
import com.ledgerapp.backend.dto.wallet.CreateWalletRequest;

public interface WalletService {

    GenericResponse createWallet(CreateWalletRequest request);

    GenericResponse getWallet(Long walletId);
}