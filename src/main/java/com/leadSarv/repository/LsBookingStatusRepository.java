package com.leadSarv.repository;

import com.leadSarv.entity.LsBookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsBookingStatusRepository extends JpaRepository<LsBookingStatus, Long> {
    List<LsBookingStatus> findByStatus(Integer status);
}
