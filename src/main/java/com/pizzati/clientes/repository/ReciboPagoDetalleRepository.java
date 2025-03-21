package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.ReciboPagoDetalle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReciboPagoDetalleRepository extends JpaRepository<ReciboPagoDetalle,Integer> {
    List<ReciboPagoDetalle> findAllByIdFactura(int idFactura);

    List<ReciboPagoDetalle> findAllByIdReciboIn(List<Integer> IdRecibo);

}
