package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.AppRecibos;
import com.pizzati.clientes.utilities.GuardarReciboObject;
import com.pizzati.clientes.utilities.ReciboRetrofit;

import java.util.Optional;

public interface AppRecibosService {
    int guardar(AppRecibos appRecibos);
    GuardarReciboObject procesar(ReciboRetrofit reciboRetrofit);
    Optional<AppRecibos> verificarSiExiste(int nrecibo, int cia,int tipo);

}
