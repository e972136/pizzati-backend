package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.ProductoApp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

public interface ProductoAppRepository extends JpaRepository<ProductoApp,Integer> {
    @Query(value = "SELECT costo_en_letras(:valor)", nativeQuery = true)
    String obtenerCostoEnLetras(@Param("valor") Double valor);
}
