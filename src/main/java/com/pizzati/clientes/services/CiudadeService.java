package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.Ciudad;
import org.springframework.stereotype.Service;

import java.util.List;


public interface CiudadeService {

    List<Ciudad> findAllByIdDepartamento(int idDepartamento);

    List<Ciudad> findAll();
}
