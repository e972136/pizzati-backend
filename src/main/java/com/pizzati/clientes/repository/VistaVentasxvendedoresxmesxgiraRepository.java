package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.vistas.VistaRecibos;
import com.pizzati.clientes.entity.vistas.VistaVentasxvendedorxmesxgira;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VistaVentasxvendedoresxmesxgiraRepository extends JpaRepository<VistaVentasxvendedorxmesxgira,Integer> {
     VistaVentasxvendedorxmesxgira findByIdAndCia(int idusuario, int cia);
}
