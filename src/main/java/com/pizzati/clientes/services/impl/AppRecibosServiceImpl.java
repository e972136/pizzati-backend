package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.AppRecibos;
import com.pizzati.clientes.entity.AppRecibosDatos;
import com.pizzati.clientes.entity.AppRecibosDetalle;
import com.pizzati.clientes.repository.AppRecibosRepository;
import com.pizzati.clientes.services.AppRecibosDatosService;
import com.pizzati.clientes.services.AppRecibosDetalleService;
import com.pizzati.clientes.services.AppRecibosService;
import com.pizzati.clientes.utilities.GuardarReciboObject;
import com.pizzati.clientes.utilities.ReciboRetrofit;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class AppRecibosServiceImpl implements AppRecibosService {
    private final AppRecibosRepository appRecibosRepository;
    private final AppRecibosDetalleService appRecibosDetalleService;
    private final AppRecibosDatosService appRecibosDatosService;

    public AppRecibosServiceImpl(AppRecibosRepository appRecibosRepository, AppRecibosDetalleService appRecibosDetalleService, AppRecibosDatosService appRecibosDatosService) {
        this.appRecibosRepository = appRecibosRepository;
        this.appRecibosDetalleService = appRecibosDetalleService;
        this.appRecibosDatosService = appRecibosDatosService;
    }
    @Override
    public int guardar(AppRecibos appRecibos) {
        return appRecibosRepository.save(appRecibos).getId();
    }
    @Override
    public GuardarReciboObject procesar(ReciboRetrofit reciboRetrofit) {
        GuardarReciboObject dev=new GuardarReciboObject();
        AppRecibos appRecibos = reciboRetrofit.getAppRecibos();
        List<AppRecibosDetalle> appRecibosDetalle=reciboRetrofit.getAppRecibosDetalles();
        List<AppRecibosDatos> appRecibosDatos=reciboRetrofit.getAppRecibosDatos();
        int idr=0;
        if(verificarSiExiste(appRecibos.getId(),appRecibos.getNrecibo()).equals(null)){
          appRecibos.setFechasistema(new Date());
             idr=guardar(appRecibos);
        }
        else
        {
            dev.setV1(0);
            dev.setV2("Este numero de recibo ya ha sido ingresado");
            return dev;
        }
        for (AppRecibosDetalle c: appRecibosDetalle
             ) {
            c.setIdapprecibo(idr);
            c.setFechasistema(new Date());
        }
        for(AppRecibosDatos c: appRecibosDatos){
            c.setIdrecibo(idr);
            c.setFechasistema(new Date());
        }
        appRecibosDetalleService.guardar(appRecibosDetalle);
        appRecibosDatosService.guardar(appRecibosDatos);

        dev.setV1(1);
        dev.setV2("Recibo ingresado exitosamente");
        return dev;
    }
    @Override
    public Optional<AppRecibos> verificarSiExiste(int id, int cia) {
      return Optional.ofNullable(appRecibosRepository.findAllByNreciboAndCia(id, cia).orElse(null));
    }
}
