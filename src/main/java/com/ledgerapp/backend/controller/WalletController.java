package com.ledgerapp.backend.controller;

import com.ledgerapp.backend.common.GenericResponse;
import com.ledgerapp.backend.dto.wallet.CreateWalletRequest;
import com.ledgerapp.backend.service.WalletService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/v1/wallets")
@Tag(name = "Wallets", description = "Wallet management APIs")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @Operation(summary = "Create wallet")
    @PostMapping
    public GenericResponse createWallet(@RequestBody CreateWalletRequest request) {
        return walletService.createWallet(request);
    }

    @Operation(summary = "Get wallet balance")
    @GetMapping("/{walletId}")
    public GenericResponse getWallet(@PathVariable Long walletId) {
        return walletService.getWallet(walletId);
    }
}