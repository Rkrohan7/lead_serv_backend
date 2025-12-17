package com.leadSarv.repository;

import com.leadSarv.entity.LsProjectInventoryStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsProjectInventoryStatusRepository extends JpaRepository<LsProjectInventoryStatus, Long> {
    List<LsProjectInventoryStatus> findByStatus(Integer status);
}
