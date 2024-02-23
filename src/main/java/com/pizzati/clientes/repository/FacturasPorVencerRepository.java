package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.FacturasPorVencer;
import com.pizzati.clientes.entity.Reporte_Ventas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FacturasPorVencerRepository extends JpaRepository<FacturasPorVencer, Integer> {
    @Query(value = "SELECT f.idfactura AS id, f.numerofactura AS nfactura, f.fechafactura AS fecha_factura, f.total AS total, f.saldo AS saldo, c.nombre AS cliente, c.diaslimite AS diascredito, (c.diaslimite - DATEDIFF(NOW(), f.fechafactura)) AS dias_restantes, v.vendedor AS vendedor , DATE_ADD(f.fechafactura, INTERVAL c.diaslimite DAY) as fecha_vencimiento " +
            "FROM factura f " +
            "INNER JOIN clientes c ON c.idcliente = f.idcliente " +
            "INNER JOIN company co ON co.id_company = f.cia " +
            "INNER JOIN vendedor v ON v.id_vendedor = f.idvendedor " +
            "WHERE (c.diaslimite - DATEDIFF(NOW(), f.fechafactura)) <= co.alertavencimiento AND f.cia = ?1 AND f.idvendedor = ?2", nativeQuery = true)
    List<FacturasPorVencer> FacturasPorVencer(int cia, int idvendedor);



}