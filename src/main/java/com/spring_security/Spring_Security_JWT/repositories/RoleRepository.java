package com.spring_security.Spring_Security_JWT.repositories;

import com.spring_security.Spring_Security_JWT.enums.ERole;
import com.spring_security.Spring_Security_JWT.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(ERole name);
}
