package com.ledgerapp.backend.serviceImpl;

import com.ledgerapp.backend.common.GenericResponse;
import com.ledgerapp.backend.dto.wallet.CreateWalletRequest;
import com.ledgerapp.backend.dto.wallet.WalletResponse;
import com.ledgerapp.backend.models.Wallet;
import com.ledgerapp.backend.repository.WalletRepository;
import com.ledgerapp.backend.service.WalletService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Slf4j
@Service
public class WalletServiceImpl implements WalletService {

    private final WalletRepository walletRepository;

    public WalletServiceImpl(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    @Override
    public GenericResponse createWallet(CreateWalletRequest request) {

        log.info("Creating wallet for user {}", request.getUserId());

        Wallet wallet = Wallet.builder()
                .userId(request.getUserId())
                .currency(request.getCurrency())
                .balance(BigDecimal.ZERO)
                .build();

        walletRepository.save(wallet);

        WalletResponse response = WalletResponse.builder()
                .walletId(wallet.getId())
                .currency(wallet.getCurrency())
                .balance(wallet.getBalance())
                .build();

        return new GenericResponse(true, "Wallet created", HttpStatus.CREATED, response);
    }

    @Override
    public GenericResponse getWallet(Long walletId) {

        log.info("Fetching wallet {}", walletId);

        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        WalletResponse response = WalletResponse.builder()
                .walletId(wallet.getId())
                .currency(wallet.getCurrency())
                .balance(wallet.getBalance())
                .build();

        return new GenericResponse(true, "Wallet retrieved", HttpStatus.OK, response);
    }
}