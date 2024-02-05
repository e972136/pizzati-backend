package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CuentaRepositery extends JpaRepository<Cuenta,Integer> {
}
