package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.ChequeoBodega;
import com.pizzati.clientes.entity.ChequeoBodegaDetalle;

import java.util.List;

public interface ChequeoBodegaService {
    ChequeoBodega findByIdorden(int id);
    Integer guardarChequeo(ChequeoBodega chequeoBodega);
    Integer guardarChequeoDetalle(ChequeoBodega chequeoBodega,List<ChequeoBodegaDetalle> chequeoBodegaDetalleList);
}

