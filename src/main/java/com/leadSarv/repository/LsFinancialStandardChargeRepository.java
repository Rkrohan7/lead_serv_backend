package com.leadSarv.repository;

import com.leadSarv.entity.LsFinancialStandardCharge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsFinancialStandardChargeRepository extends JpaRepository<LsFinancialStandardCharge, Long> {
    List<LsFinancialStandardCharge> findByStatus(Integer status);
}
