package com.leadSarv.repository;

import com.leadSarv.entity.LsLeadClientProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsLeadClientProfileRepository extends JpaRepository<LsLeadClientProfile, Long> {
    List<LsLeadClientProfile> findByStatus(Integer status);
}
