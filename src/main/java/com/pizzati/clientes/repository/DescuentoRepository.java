package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Descuento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DescuentoRepository extends JpaRepository<Descuento, Integer> {
}
