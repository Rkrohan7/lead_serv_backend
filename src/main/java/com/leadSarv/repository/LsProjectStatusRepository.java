package com.leadSarv.repository;

import com.leadSarv.entity.LsProjectStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsProjectStatusRepository extends JpaRepository<LsProjectStatus, Long> {
    List<LsProjectStatus> findByStatus(Integer status);
}
