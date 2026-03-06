package com.ledgerapp.backend.models;

import com.ledgerapp.backend.enums.TransactionStatus;
import com.ledgerapp.backend.enums.TransactionType;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Index;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.FetchType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import com.ledgerapp.backend.common.BaseEntity;

import java.math.BigDecimal;

@Entity
@Table(
        name = "transactions",
        indexes = {
                @Index(name = "idx_tx_reference", columnList = "reference"),
                @Index(name = "idx_tx_status", columnList = "status"),
                @Index(name = "idx_tx_provider_ref", columnList = "provider_reference")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Transaction extends BaseEntity {

    private Long senderAccountId;

    private Long recipientAccountId;

    private BigDecimal sourceAmount;

    private BigDecimal destinationAmount;

    private BigDecimal fxRate;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wallet_id", nullable = false)
    private Wallet wallet;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(unique = true, nullable = false)
    private String reference;

    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionStatus status;

    private String providerReference;
}