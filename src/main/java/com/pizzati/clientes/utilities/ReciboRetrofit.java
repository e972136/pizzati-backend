package com.pizzati.clientes.utilities;

import com.pizzati.clientes.entity.AppRecibos;
import com.pizzati.clientes.entity.AppRecibosDatos;
import com.pizzati.clientes.entity.AppRecibosDetalle;

import java.util.List;

public class ReciboRetrofit {
    AppRecibos appRecibos;
    List<AppRecibosDetalle> appRecibosDetalles;
    List<AppRecibosDatos> appRecibosDatos;

    public ReciboRetrofit(AppRecibos appRecibos, List<AppRecibosDetalle> appRecibosDetalles, List<AppRecibosDatos> appRecibosDatos) {
        this.appRecibos = appRecibos;
        this.appRecibosDetalles = appRecibosDetalles;
        this.appRecibosDatos = appRecibosDatos;
    }

    public ReciboRetrofit() {
    }

    public AppRecibos getAppRecibos() {
        return appRecibos;
    }

    public void setAppRecibos(AppRecibos appRecibos) {
        this.appRecibos = appRecibos;
    }

    public List<AppRecibosDetalle> getAppRecibosDetalles() {
        return appRecibosDetalles;
    }

    public void setAppRecibosDetalles(List<AppRecibosDetalle> appRecibosDetalles) {
        this.appRecibosDetalles = appRecibosDetalles;
    }

    public List<AppRecibosDatos> getAppRecibosDatos() {
        return appRecibosDatos;
    }

    public void setAppRecibosDatos(List<AppRecibosDatos> appRecibosDatos) {
        this.appRecibosDatos = appRecibosDatos;
    }
}
