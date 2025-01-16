package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.ChequeoBodegaDetalle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ChequeoBodegaDetalleRepository extends JpaRepository<ChequeoBodegaDetalle,Integer> {
    Optional<ChequeoBodegaDetalle> findByIdproductoAndIdchequeobodega(int idproducto,int idcb);

}
