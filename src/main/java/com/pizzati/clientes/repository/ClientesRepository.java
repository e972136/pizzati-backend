package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Clientes;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClientesRepository extends JpaRepository<Clientes, Long> {

    Page<Clientes> findAllByCia(int cia, Pageable page);

    List<Clientes> findAllByCiaOrderByNombre(int cia);


    Page<Clientes> findAllByCiaAndIdentidadContainingOrCiaAndNombreContaining(Integer cia, String busqueda, Integer cia1, String busqueda1, Pageable page);
}
