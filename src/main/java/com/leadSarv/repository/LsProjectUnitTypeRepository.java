package com.leadSarv.repository;

import com.leadSarv.entity.LsProjectUnitType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsProjectUnitTypeRepository extends JpaRepository<LsProjectUnitType, Long> {
    List<LsProjectUnitType> findByStatus(Integer status);
}
