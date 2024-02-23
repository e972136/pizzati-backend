package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.CatalogoClientes;
import com.pizzati.clientes.entity.Reporte_Ventas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ReporteDeVentasRepository extends JpaRepository<Reporte_Ventas, Integer> {
    String sql = "select f.idfactura as id, f.numerofactura as nfactura, \n" +
            "f.total as total, f.fechafactura as fecha, \n" +
            "c.nombre as cliente, g.id_gira as idgira, g.gira as nombregira,\n" +
            "f.idvendedor \n" +
            "from factura f\n" +
            "inner join clientes c on c.idcliente =f.idcliente\n" +
            "inner join gira g on g.id_gira = c.gira\n" +
            "inner join vendedor v on v.id_vendedor=g.id_vendedor and f.idvendedor=v.id_vendedor"+
            " WHERE f.cia = ?1 AND f.idvendedor = ?2 AND f.fechafactura BETWEEN ?3 AND ?4 AND c.gira BETWEEN ?5 AND ?6 AND f.estado != 0 ORDER BY g.id_gira;";

    @Query(value = sql, nativeQuery = true)
    List<Reporte_Ventas> ReporteVentas(int cia, int idvendedor, String fi, String ff, String gi, String gf);



}