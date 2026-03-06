package com.ledgerapp.backend.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import jakarta.persistence.Index;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import com.ledgerapp.backend.common.BaseEntity;

import java.math.BigDecimal;

@Entity
@Table(name="wallets",
       indexes = {
           @Index(name="idx_wallet_user", columnList="user_id")
       })
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Wallet extends BaseEntity {

    @Column(name = "user_id", nullable = false, unique = true)
    private Long userId;

    private String currency;

    @Column(nullable = false)
    private BigDecimal balance;

}