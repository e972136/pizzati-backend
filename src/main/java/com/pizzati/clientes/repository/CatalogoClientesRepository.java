package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.CatalogoClientes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CatalogoClientesRepository extends JpaRepository<CatalogoClientes, Integer> {
    String sql="select distinct c.idcliente as ID,c.rtn as RTN, c.nombre AS NOMBRE, c.direccion AS DIRECCION, c.numerotelefono AS TELEFONO, co.company AS COMPANY, d.departamento AS DEPTO \n" +
            "from cliente c \n" +
            "inner join departamento d on c.departamento=d.id_departamento \n" +
            "inner join company co on co.id_company=c.cia \n" +
            "where c.cia=:cia and c.estado IN (1,0)";
    @Query(value=sql,nativeQuery = true)
    List<CatalogoClientes> catalogoCliente(int cia);


}
