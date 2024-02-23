package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Cobros;
import com.pizzati.clientes.entity.FacturasPorVencer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CobrosRepository extends JpaRepository<FacturasPorVencer, Integer> {
    @Query(value = "select c.nombre as cliente,f.idfactura as idfactura,c.gira as codgira, g.gira as nombregira, r.id as reciboid, r.fechaingreso as fecharecibo, da.id as idpago, r.nrecibo, d.monto as abono, d.saldoanterior as saldoanterior,\n" +
            "d.nuevosaldo as nuevosaldo, r.monto as totalrecibo,\n" +
            "f.numerofactura, case r.tipo when 2 then 'N.C' when 1 then 'REC' end as tipo, t.descripcion as metodopago,\n" +
            "da.referencia as referencia, b.nombre as banco, da.monto as montopago, max(da.fechadocumento) as fechaefectiva, \n" +
            "datediff(max(da.fechadocumento),f.fechafactura) as diferencia_de_dias, f.fechafactura as fechafactura\n" +
            "from clientes c \n" +
            "inner join gira g on g.id_gira = c.gira \n" +
            "inner join apprecibos r on r.idcliente = c.idcliente \n" +
            "inner join apprecibosdetalle d on d.idapprecibo = r.id \n" +
            "inner join apprecibosdatos da on da.idrecibo = r.id \n" +
            "inner join factura f on f.idfactura = d.idfactura \n" +
            "inner join tablas t on t.idgrupo = da.tipo and t.grupo='metodos_de_pago' \n" +
            "inner join banco b on b.idbanco = da.idbanco  \n" +
            "inner join company ci on ci.id_company=r.cia\n" +
            "where r.fechasistema between ?fi and ?ff and r.idvendedor=?idvendedor\n" +
            "group by g.id_gira, r.id, f.idfactura", nativeQuery = true)
    List<Cobros> getCobros(String fi, String ff, int idvendedor);



}