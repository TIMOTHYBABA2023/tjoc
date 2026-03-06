package com.ledgerapp.backend.repository;

import com.ledgerapp.backend.models.approles.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

//    Optional<Role> findByRoleName(String roleName);
}