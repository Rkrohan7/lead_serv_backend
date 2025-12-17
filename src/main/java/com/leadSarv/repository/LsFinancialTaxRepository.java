package com.leadSarv.repository;

import com.leadSarv.entity.LsFinancialTax;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsFinancialTaxRepository extends JpaRepository<LsFinancialTax, Long> {
    List<LsFinancialTax> findByStatus(Integer status);
}
