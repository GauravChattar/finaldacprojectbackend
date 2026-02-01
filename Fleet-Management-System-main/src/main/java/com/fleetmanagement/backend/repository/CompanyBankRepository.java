package com.fleetmanagement.backend.repository;

import com.fleetmanagement.backend.entity.CompanyBank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompanyBankRepository extends JpaRepository<CompanyBank, Long> {
    // We only ever need to find the one and only bank record
}