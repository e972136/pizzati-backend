package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Cobros;
import com.pizzati.clientes.entity.CobrosSubReporte;
import com.pizzati.clientes.entity.FacturasPorVencer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CobrosSubReporteRepository extends JpaRepository<FacturasPorVencer, Integer> {
    @Query(value = "select da.id as idpago, t.descripcion as metodopago, da.referencia as referencia, b.nombre as banco, da.idrecibo, da.monto as montopago, da.fechadocumento as fechaefectiva from \n" +
            "apprecibosdatos da inner join tablas t on t.idgrupo = da.tipo and t.grupo='metodos_de_pago' \n" +
            "inner join banco b on b.idbanco = da.idbanco WHERE da.idrecibo=$P{idrecibo}", nativeQuery = true)
    List<CobrosSubReporte> getCobrosSubReporte();



}