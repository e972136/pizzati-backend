package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Vendedor;
import com.pizzati.clientes.entity.dao.VendedorVentasDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface VendedorRepository extends JpaRepository<Vendedor,Integer> {
    List<Vendedor> findAllByCiaOrderByNombreVendedor(int cia);

    @Query(value = "SELECT new VendedorVentasDto(v.id,v.nombreVendedor,v.cia, month(f.fechafactura), year(f.fechafactura),sum(f.total),sum(f.saldo), count(f.id),' ',' ') " +
            "FROM Vendedor as v, Factura f " +
            "where (f.idVendedor = v.id) " +
            "GROUP by v.id,v.nombreVendedor,v.cia, month(f.fechafactura), year(f.fechafactura) " +
            "order by sum(f.total) desc"
            )
    List<VendedorVentasDto> traerVentas();
}
