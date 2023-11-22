package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarcaRepository extends JpaRepository<Marca,Integer> {
}
