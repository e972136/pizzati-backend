package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Kardex;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KardexRepository extends JpaRepository<Kardex,Long> {
    List<Kardex> findAllByproductoIdOrderByFechaDesc(int id);
}
