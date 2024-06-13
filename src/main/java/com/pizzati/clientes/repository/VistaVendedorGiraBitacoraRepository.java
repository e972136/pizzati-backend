package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.vistas.VistaVendedorGiraBitacora;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VistaVendedorGiraBitacoraRepository extends JpaRepository<VistaVendedorGiraBitacora,Integer> {
    List<VistaVendedorGiraBitacora> findAllByIdvendedorAndCia(int id, int cia);
}
