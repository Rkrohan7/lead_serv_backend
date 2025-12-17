package com.leadSarv.repository;

import com.leadSarv.entity.LsUserRoleMenuAccess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LsUserRoleMenuAccessRepository extends JpaRepository<LsUserRoleMenuAccess, Long> {
    List<LsUserRoleMenuAccess> findByRoleName(String roleName);
    List<LsUserRoleMenuAccess> findByStatus(Integer status);
}
