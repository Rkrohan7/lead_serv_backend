package com.leadSarv.repository;

import com.leadSarv.entity.LsConditionalRegistrationAmountRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsConditionalRegistrationAmountRuleRepository extends JpaRepository<LsConditionalRegistrationAmountRule, Long> {
    List<LsConditionalRegistrationAmountRule> findByStatus(Integer status);
}
