package com.leadSarv.repository;

import com.leadSarv.entity.LsLeadSiteVisitStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsLeadSiteVisitStatusRepository extends JpaRepository<LsLeadSiteVisitStatus, Long> {
    List<LsLeadSiteVisitStatus> findByStatus(Integer status);
}
