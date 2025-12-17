package com.leadSarv.repository;

import com.leadSarv.entity.LsProjectType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsProjectTypeRepository extends JpaRepository<LsProjectType, Long> {
    List<LsProjectType> findByStatus(Integer status);
}
