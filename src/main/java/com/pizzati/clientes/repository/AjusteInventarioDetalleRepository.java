package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.AjusteInventarioDetalle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AjusteInventarioDetalleRepository extends JpaRepository<AjusteInventarioDetalle,Integer> {

    List<AjusteInventarioDetalle> findAllByajusteid(Integer ajusteid);
}
