package com.ledgerapp.backend.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Index;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import com.ledgerapp.backend.common.BaseEntity;

import java.math.BigDecimal;

@Entity
@Table(
        name = "accounts",
        indexes = {
                @Index(name = "idx_account_owner", columnList = "owner_id"),
                @Index(name = "idx_account_currency", columnList = "currency")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Account extends BaseEntity {

    @Column(name = "owner_id", nullable = false)
    private Long ownerId;

    @Column(nullable = false)
    private String currency;

    @Column(nullable = false)
    private BigDecimal balance;

}