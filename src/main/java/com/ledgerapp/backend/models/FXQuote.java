package com.ledgerapp.backend.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Index;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import com.ledgerapp.backend.common.BaseEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "fx_quotes",
        indexes = {
                @Index(name = "idx_fx_pair", columnList = "source_currency,destination_currency")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class FXQuote extends BaseEntity {

    private String sourceCurrency;

    private String destinationCurrency;

    private BigDecimal rate;

    private LocalDateTime expiresAt;

}