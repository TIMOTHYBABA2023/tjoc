package com.ledgerapp.backend.dto.ledger;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LedgerEntryResponse {

    private Long id;

    private Long walletId;

    private BigDecimal debit;

    private BigDecimal credit;

    private String reference;

    private LocalDateTime createdAt;
}