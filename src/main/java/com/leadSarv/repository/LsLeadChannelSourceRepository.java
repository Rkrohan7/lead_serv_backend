package com.leadSarv.repository;

import com.leadSarv.entity.LsLeadChannelSource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsLeadChannelSourceRepository extends JpaRepository<LsLeadChannelSource, Long> {
    List<LsLeadChannelSource> findByStatus(Integer status);
}
