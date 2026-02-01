package com.fleetmanagement.backend.dao.impl;

import com.fleetmanagement.backend.dao.CompanyBankDao;
import com.fleetmanagement.backend.entity.CompanyBank;
import com.fleetmanagement.backend.repository.CompanyBankRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public class CompanyBankDaoImpl implements CompanyBankDao {

    private final CompanyBankRepository repository;

    public CompanyBankDaoImpl(CompanyBankRepository repository) {
        this.repository = repository;
    }

    @Override
    public CompanyBank getMasterBank() {
        // We lock the system to use ID 1 as the master ledger record
        return repository.findById(1L).orElseGet(() -> {
            CompanyBank newBank = CompanyBank.builder()
                    .id(1L)
                    .totalCompanyProfit(BigDecimal.ZERO)
                    .totalMaintenanceFund(BigDecimal.ZERO)
                    .lifetimeRevenue(BigDecimal.ZERO)
                    .build();
            return repository.save(newBank);
        });
    }

    @Override
    public void save(CompanyBank bank) {
        repository.save(bank);
    }
}