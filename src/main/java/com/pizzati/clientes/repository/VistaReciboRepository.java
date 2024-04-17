package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.vistas.VistaRecibos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VistaReciboRepository extends JpaRepository<VistaRecibos,Integer> {
        List<VistaRecibos> findAllByCiaAndIdfactura(int cia,int idfactura);
}
