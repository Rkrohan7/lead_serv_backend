package com.leadSarv.repository;

import com.leadSarv.entity.LsConditionalStampDutyRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsConditionalStampDutyRuleRepository extends JpaRepository<LsConditionalStampDutyRule, Long> {
    List<LsConditionalStampDutyRule> findByStatus(Integer status);
}
