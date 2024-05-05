package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.vistas.VistaClientesInfo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface VistaClientesInfoRepository extends JpaRepository<VistaClientesInfo,String> {

    @Query(value = "SELECT DISTINCT gira_nombre FROM v_clientes_info where cia=:cia order by gira_nombre",nativeQuery = true)
    List<String> obtenerGirasAsignadas(int cia);


    Page<VistaClientesInfo> findAllByCiaAndGira(int cia, String gira, Pageable page);

    Page<VistaClientesInfo> findAllByCiaAndGiraAndNombreContaining(int cia, String gira, String busqueda, Pageable page);
}
