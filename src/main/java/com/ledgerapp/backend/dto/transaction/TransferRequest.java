package com.ledgerapp.backend.dto.transaction;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class TransferRequest {

    @NotNull(message = "Receiver account ID required")
    private Long receiverAccountId;

    @Positive(message = "Amount must be greater than zero")
    private BigDecimal amount;

}