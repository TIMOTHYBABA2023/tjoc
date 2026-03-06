package com.ledgerapp.backend.controller;

import com.ledgerapp.backend.common.GenericResponse;
import com.ledgerapp.backend.service.LedgerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/v1/ledger")
@Tag(name = "Ledger", description = "Double-entry ledger APIs")
public class LedgerController {

    private final LedgerService ledgerService;

    public LedgerController(LedgerService ledgerService) {
        this.ledgerService = ledgerService;
    }

    @Operation(summary = "Get ledger entries for wallet")
    @GetMapping("/wallet/{walletId}")
    public GenericResponse getWalletLedger(
            @PathVariable Long walletId) {
        return ledgerService.getWalletLedger(walletId);
    }
}