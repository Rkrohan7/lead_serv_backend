package com.leadSarv.repository;

import com.leadSarv.entity.LsRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LsRoleRepository extends JpaRepository<LsRole, Long> {

    Optional<LsRole> findByRoleName(String roleName);

    boolean existsByRoleName(String roleName);

    List<LsRole> findByStatus(Integer status);

    Optional<LsRole> findByIdAndStatus(Long id, Integer status);
}
