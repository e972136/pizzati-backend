package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Clientes;
import com.pizzati.clientes.entity.Factura;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FacturaRepository extends JpaRepository<Factura,Integer> {
    List<Factura> findAllByCia(int cia);

    Optional<Factura> findByIdAndCia(int facturaId, int cia);


    Optional<Factura> findByNumeroFacturaAndCia(String numerofactura, int cia);

//    @Query(value = "SELECT * FROM ",nativeQuery = true)
    List<Factura> findAllByClienteOrderByFechafacturaDesc(Clientes idCliente);

    List<Factura> findAllByCiaOrderByIdDesc(int cia);
}
