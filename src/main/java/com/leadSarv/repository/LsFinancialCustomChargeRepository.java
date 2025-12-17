package com.leadSarv.repository;

import com.leadSarv.entity.LsFinancialCustomCharge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsFinancialCustomChargeRepository extends JpaRepository<LsFinancialCustomCharge, Long> {
    List<LsFinancialCustomCharge> findByStatus(Integer status);
}
