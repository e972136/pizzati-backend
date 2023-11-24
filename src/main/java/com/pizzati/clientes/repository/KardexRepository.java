package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Kardex;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KardexRepository extends JpaRepository<Kardex,Long> {
}
