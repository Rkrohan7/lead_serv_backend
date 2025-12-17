package com.leadSarv.repository;

import com.leadSarv.entity.LsLeadTaskPriority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsLeadTaskPriorityRepository extends JpaRepository<LsLeadTaskPriority, Long> {
    List<LsLeadTaskPriority> findByStatus(Integer status);
}
