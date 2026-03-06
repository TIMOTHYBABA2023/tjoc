package com.ledgerapp.backend.serviceImpl;

import com.ledgerapp.backend.common.GenericResponse;
import com.ledgerapp.backend.repository.LedgerEntryRepository;
import com.ledgerapp.backend.service.LedgerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class LedgerServiceImpl implements LedgerService {

    private final LedgerEntryRepository ledgerRepository;

    public LedgerServiceImpl(LedgerEntryRepository ledgerRepository) {
        this.ledgerRepository = ledgerRepository;
    }

    @Override
    public GenericResponse getWalletLedger(Long walletId) {

        log.info("Fetching ledger for wallet {}", walletId);

        return new GenericResponse(
                true,
                "Ledger retrieved",
                HttpStatus.OK,
                ledgerRepository.findByWalletId(walletId)
        );
    }
}