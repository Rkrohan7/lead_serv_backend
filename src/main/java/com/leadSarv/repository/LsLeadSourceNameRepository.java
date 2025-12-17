package com.leadSarv.repository;

import com.leadSarv.entity.LsLeadSourceName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsLeadSourceNameRepository extends JpaRepository<LsLeadSourceName, Long> {
    List<LsLeadSourceName> findByStatus(Integer status);
}
