package com.leadSarv.repository;

import com.leadSarv.entity.LsLeadStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsLeadStatusRepository extends JpaRepository<LsLeadStatus, Long> {
    List<LsLeadStatus> findByStatus(Integer status);
}
