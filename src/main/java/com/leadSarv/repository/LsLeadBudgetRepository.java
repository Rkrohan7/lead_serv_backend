package com.leadSarv.repository;

import com.leadSarv.entity.LsLeadBudget;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsLeadBudgetRepository extends JpaRepository<LsLeadBudget, Long> {
    List<LsLeadBudget> findByStatus(Integer status);
}
