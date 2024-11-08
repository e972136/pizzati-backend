package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.DescripcionesObligatorias;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Set;

public interface DescripcionesObligatoriasRepository extends JpaRepository<DescripcionesObligatorias,Integer> {
    List<DescripcionesObligatorias> findAllByCodigoProductoIn(Set<String> codigos);
}
