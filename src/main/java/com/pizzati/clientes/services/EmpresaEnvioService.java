package com.pizzati.clientes.services;
import com.pizzati.clientes.entity.EmpresaEnvio;
import java.util.List;
public interface EmpresaEnvioService {
    List<EmpresaEnvio> findAllByCia(int cia);
}

