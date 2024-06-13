package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.vistas.VistaClientesBitacora;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface VistaClientesBitacoraRepository extends JpaRepository<VistaClientesBitacora,Integer> {
    List<VistaClientesBitacora> findAllByIdgiraAndCia(int id, int cia);
}