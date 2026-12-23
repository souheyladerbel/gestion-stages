package com.iit.gestionstages.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iit.gestionstages.entity.Role;

public interface RoleRepository extends JpaRepository<Role, String> {
}
