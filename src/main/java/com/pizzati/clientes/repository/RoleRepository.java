package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Integer> {
}
