package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.AppRecibos;
import com.pizzati.clientes.entity.AppRecibosDatos;
import com.pizzati.clientes.entity.AppRecibosDetalle;
import com.pizzati.clientes.repository.AppRecibosRepository;
import com.pizzati.clientes.services.AppRecibosDatosService;
import com.pizzati.clientes.services.AppRecibosDetalleService;
import com.pizzati.clientes.services.AppRecibosService;
import com.pizzati.clientes.services.UsuarioService;
import com.pizzati.clientes.utilities.GuardarReciboObject;
import com.pizzati.clientes.utilities.LoggerColor;
import com.pizzati.clientes.utilities.ReciboRetrofit;
import org.springframework.stereotype.Service;
import org.slf4j.LoggerFactory;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class AppRecibosServiceImpl implements AppRecibosService {
    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));
    private final AppRecibosRepository appRecibosRepository;
    private final AppRecibosDetalleService appRecibosDetalleService;
    private final AppRecibosDatosService appRecibosDatosService;
    private final UsuarioService usuarioService ;

    public AppRecibosServiceImpl(AppRecibosRepository appRecibosRepository, AppRecibosDetalleService appRecibosDetalleService, AppRecibosDatosService appRecibosDatosService, UsuarioService usuarioService) {
        this.appRecibosRepository = appRecibosRepository;
        this.appRecibosDetalleService = appRecibosDetalleService;
        this.appRecibosDatosService = appRecibosDatosService;
        this.usuarioService = usuarioService;
    }
    @Override
    public int guardar(AppRecibos appRecibos) {
        appRecibos.setId(null);
        return appRecibosRepository.save(appRecibos).getId();
    }

    @Override
    public GuardarReciboObject procesar(ReciboRetrofit reciboRetrofit) {
        GuardarReciboObject dev=new GuardarReciboObject();

        Date fecha = new Date();

        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");

        String fechaFormateada1 = formato.format(fecha);
        AppRecibos appRecibos = reciboRetrofit.getAppRecibos();

        log.infoBlue("prueba:"+reciboRetrofit.getAppRecibos().getId());
        List<AppRecibosDetalle> appRecibosDetalle=reciboRetrofit.getAppRecibosDetalles();
        List<AppRecibosDatos> appRecibosDatos=reciboRetrofit.getAppRecibosDatos();
        Double s=0.00;
        for (AppRecibosDetalle a : appRecibosDetalle
             ) {
            s=s+a.getMonto().doubleValue();
        }
        appRecibos.setMonto(new BigDecimal(s));
        log.infoGreen("tot"+s);
        int idr=0;


          appRecibos.setFechasistema(fechaFormateada1);
        if(verificarSiExiste(appRecibos.getNrecibo(),appRecibos.getCia(),appRecibos.getTipo()).isEmpty()){
            appRecibos.setIdvendedor(usuarioService.getIdVendedor(appRecibos.getIdvendedor()).getVendedorid());
            appRecibos.setId(0);
             idr=guardar(appRecibos);

        }else{
            dev.setV1(0);
            dev.setV2("Numero de documento ya utilizado");
            return dev;
        }

        for (AppRecibosDetalle c: appRecibosDetalle
             ) {
            c.setId(0);
            c.setIdapprecibo(0);
            c.setIdapprecibo(idr);
            c.setFechasistema(fechaFormateada1);
        }
        for(AppRecibosDatos c: appRecibosDatos){
            c.setId(0);
            c.setIdrecibo(0);
            c.setIdrecibo(idr);
            c.setFechasistema(fechaFormateada1);
        }
        appRecibosDetalleService.guardar(appRecibosDetalle);
        appRecibosDatosService.guardar(appRecibosDatos);

        dev.setV1(1);
        dev.setV2("Recibo ingresado exitosamente");
        return dev;



    }
    @Override
    public Optional<AppRecibos> verificarSiExiste(int nrecibo, int cia,int tipo) {
      return appRecibosRepository.findFirstByNreciboAndCiaAndTipo(nrecibo, cia,tipo);
    }
}
