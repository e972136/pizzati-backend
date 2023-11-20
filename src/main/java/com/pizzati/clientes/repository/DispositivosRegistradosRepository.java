package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.DispositivosRegistrados;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DispositivosRegistradosRepository extends JpaRepository<DispositivosRegistrados, Integer> {
    DispositivosRegistrados findByDispositivo(String dispositivo);
}
