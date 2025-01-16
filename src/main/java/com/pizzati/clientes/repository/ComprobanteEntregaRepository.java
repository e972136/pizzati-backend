package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.ComprobanteEntrega;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ComprobanteEntregaRepository extends JpaRepository<ComprobanteEntrega,Integer> {
    Optional<ComprobanteEntrega> findByFacturaid(int id );
}