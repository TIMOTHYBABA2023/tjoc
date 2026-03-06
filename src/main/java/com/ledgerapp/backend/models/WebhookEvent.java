package com.ledgerapp.backend.models;

import jakarta.persistence.Table;
import jakarta.persistence.Index;
import jakarta.persistence.Entity;
import jakarta.persistence.Lob;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import com.ledgerapp.backend.common.BaseEntity;

import java.math.BigDecimal;

@Entity
@Table(
        name = "webhook_events",
        indexes = {
                @Index(name = "idx_webhook_ref", columnList = "provider_reference")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class WebhookEvent extends BaseEntity {

    private String providerReference;

    @Lob
    private String payload;

    private Boolean processed = false;

}