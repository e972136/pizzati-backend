package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.AjusteInventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AjusteInventarioRepository extends JpaRepository<AjusteInventario,Integer> {

    @Query(value = "select max(CAST(a.n_documento AS SIGNED)) " +
            "FROM AjusteInventario a " +
            "WHERE a.tipo = ?1 " +
            "AND a.cia = ?2",nativeQuery = true)
    Long findNextNumeroDocumento(int tipo, int cia);

    List<AjusteInventario> findAllByTipo(Integer tipoAjuste);
}
