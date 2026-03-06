package com.ledgerapp.backend.dto.transaction;


import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class TransactionResponse {

    private Long id;

    private BigDecimal amount;

    private String reference;

    private String status;

    private String type;

    private LocalDateTime createdAt;

}