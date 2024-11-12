package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.SolicitudProductos;
import com.pizzati.clientes.entity.SolicitudProductosDetalle;
import com.pizzati.clientes.repository.SolicitudProductosDetalleRepository;
import com.pizzati.clientes.repository.SolicitudProductosRepository;
import com.pizzati.clientes.services.SolicitudProductosService;
import net.sf.jasperreports.engine.JRException;
import org.springframework.stereotype.Service;


import java.io.FileNotFoundException;
import java.util.List;

@Service
public class SolicitudProductosServiceImpl implements SolicitudProductosService {

    private final SolicitudProductosRepository solicitudProductosRepository;
    private final SolicitudProductosDetalleRepository solicitudProductosDetalleRepository;

    public SolicitudProductosServiceImpl(SolicitudProductosRepository solicitudProductosRepository, SolicitudProductosDetalleRepository solicitudProductosDetalleRepository, SolicitudProductosRepository solicitudProductosRepository1, SolicitudProductosDetalleRepository solicitudProductosDetalleRepository1) {


        this.solicitudProductosRepository = solicitudProductosRepository1;
        this.solicitudProductosDetalleRepository = solicitudProductosDetalleRepository1;
    }

    @Override
    public Integer saveSolicitud(SolicitudProductos solicitudProductos,List<SolicitudProductosDetalle> solicitudProductosDetalles) {

        int x= solicitudProductosRepository.save(solicitudProductos).getId();
        List<SolicitudProductosDetalle> lista=solicitudProductosDetalles;
        for(SolicitudProductosDetalle s: lista)
            s.setIdsolicitud(x);
        solicitudProductosDetalleRepository.saveAll(lista);
        /*try {
            emailService.sendEmailWithAttachment("junioreduardomorales0000099@gmail.com", "Solicitud de producto", "Productos a agregar a orden de compra", solicitudProductos.getCia(),x);
            return x;
        } catch (MessagingException e) {
            System.out.println("Error al enviar el correo: " + e.getMessage());
        } catch (JRException e) {
            throw new RuntimeException(e);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }*/
        return x;
    }
}

