package com.leadSarv.repository;

import com.leadSarv.entity.LsLeadCurrentLivingPlace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsLeadCurrentLivingPlaceRepository extends JpaRepository<LsLeadCurrentLivingPlace, Long> {
    List<LsLeadCurrentLivingPlace> findByStatus(Integer status);
}
