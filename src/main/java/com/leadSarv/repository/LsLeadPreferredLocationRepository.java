package com.leadSarv.repository;

import com.leadSarv.entity.LsLeadPreferredLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsLeadPreferredLocationRepository extends JpaRepository<LsLeadPreferredLocation, Long> {
    List<LsLeadPreferredLocation> findByStatus(Integer status);
}
