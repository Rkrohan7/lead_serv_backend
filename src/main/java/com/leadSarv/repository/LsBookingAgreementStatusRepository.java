package com.leadSarv.repository;

import com.leadSarv.entity.LsBookingAgreementStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsBookingAgreementStatusRepository extends JpaRepository<LsBookingAgreementStatus, Long> {
    List<LsBookingAgreementStatus> findByStatus(Integer status);
}
