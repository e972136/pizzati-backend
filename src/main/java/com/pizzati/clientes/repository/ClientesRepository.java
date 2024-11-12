package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Clientes;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

public interface ClientesRepository extends JpaRepository<Clientes, Long> {

    Page<Clientes> findAllByCia(int cia, Pageable page);

    List<Clientes> findAllByCiaOrderByNombre(int cia);
    Clientes findFirstByRtnAndCia(String rtn,int cia);
    Clientes findFirstByIdentidadAndCia(String identidad, int cia);

    Page<Clientes> findAllByCiaAndIdentidadContainingAndLimiteGreaterThanOrCiaAndNombreContainingAndLimiteGreaterThan(Integer cia, String busqueda, BigDecimal minimo, Integer cia1, String busqueda1, BigDecimal minimo1, Pageable page);

    Page<Clientes> findAllByCiaAndLimiteGreaterThan(int cia, BigDecimal minimo, Pageable page);

    Page<Clientes> findAllByCiaAndNombreContaining(int cia, String busqueda, Pageable page);

    Page<Clientes> findAllByCiaAndRtnContainingOrCiaAndNombreContaining(Integer cia, String busqueda, Integer cia1, String busqueda1, Pageable page);

    Clientes findByRtnAndNombreAndCia(String rtnCliente,String nombreCliente, Integer cia);

    List<Clientes> findAllByIdIn(Set<Long> clientesPedido);

    Clientes findFirstByNombreAndCia(String consumidorFinal, Integer cia);
}
