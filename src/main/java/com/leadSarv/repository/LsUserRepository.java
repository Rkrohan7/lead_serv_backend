package com.leadSarv.repository;

import com.leadSarv.entity.LsUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LsUserRepository extends JpaRepository<LsUser, Long> {

    Optional<LsUser> findByUsername(String username);

    Optional<LsUser> findByEmail(String email);

    Optional<LsUser> findByMobileNumber(String mobileNumber);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByMobileNumber(String mobileNumber);

    List<LsUser> findByStatus(Integer status);

    Optional<LsUser> findByIdAndStatus(Long id, Integer status);

    List<LsUser> findByReportingToId(Long reportingToId);

    List<LsUser> findByRoleId(Long roleId);
}
