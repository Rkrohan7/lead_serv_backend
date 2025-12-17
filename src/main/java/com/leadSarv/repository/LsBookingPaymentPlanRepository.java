package com.leadSarv.repository;

import com.leadSarv.entity.LsBookingPaymentPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsBookingPaymentPlanRepository extends JpaRepository<LsBookingPaymentPlan, Long> {
    List<LsBookingPaymentPlan> findByStatus(Integer status);
}
