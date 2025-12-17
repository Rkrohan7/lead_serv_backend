package com.leadSarv.repository;

import com.leadSarv.entity.LsBookingPossessionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsBookingPossessionStatusRepository extends JpaRepository<LsBookingPossessionStatus, Long> {
    List<LsBookingPossessionStatus> findByStatus(Integer status);
}
