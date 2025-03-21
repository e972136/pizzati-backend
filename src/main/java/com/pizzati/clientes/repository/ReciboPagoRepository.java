package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.ReciboPago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ReciboPagoRepository extends JpaRepository<ReciboPago,Integer> {

    @Query(
            value="select MAX(cast(numero_recibo as unsigned))+1 from recibopago where tipo=0 and cia=:cia",
            nativeQuery = true
    )
    Integer obtenerSiguienteRecibo(int cia);

    Optional<ReciboPago> findBynumeroReciboAndCia(String numeroRecibo,int cia);


    List<ReciboPago> findAllByIdCliente(int idcliente);
}
