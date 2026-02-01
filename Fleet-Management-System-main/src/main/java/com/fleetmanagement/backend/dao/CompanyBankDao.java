package com.fleetmanagement.backend.dao;

import com.fleetmanagement.backend.entity.CompanyBank;

public interface CompanyBankDao {
    /**
     * Retrieves the single master record for company finances.
     * If it doesn't exist (first time use), it initializes one.
     */
    CompanyBank getMasterBank();

    /**
     * Persists the updated financial totals.
     */
    void save(CompanyBank bank);
}