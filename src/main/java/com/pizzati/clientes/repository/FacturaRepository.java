package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Clientes;
import com.pizzati.clientes.entity.Factura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface FacturaRepository extends JpaRepository<Factura,Long> {
    List<Factura> findAllByCia(int cia);

    Optional<Factura> findByIdAndCia(long facturaId, int cia);


    Optional<Factura> findByNumeroFacturaAndCia(String numerofactura, int cia);

//    @Query(value = "SELECT * FROM ",nativeQuery = true)
    List<Factura> findAllByClienteOrderByFechafacturaDesc(Clientes idCliente);

    List<Factura> findAllByCiaOrderByIdDesc(int cia);

    @Query(value = "SELECT sum(saldo) FROM factura where idcliente = :idCliente",nativeQuery = true)
    BigDecimal saldoPorCliente(int idCliente);
}
