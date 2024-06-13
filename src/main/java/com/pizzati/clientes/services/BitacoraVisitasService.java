package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.BitacoraVisitas;
import com.pizzati.clientes.entity.BitacoraVisitasDetalle;
import com.pizzati.clientes.entity.vistas.VistaClientesBitacora;
import com.pizzati.clientes.entity.vistas.VistaVendedorGiraBitacora;

import java.util.List;

public interface BitacoraVisitasService {
    int saveBitacoraVisita(BitacoraVisitas bitacoraVisitas);
    int saveBitacoraVisitaDetalle(BitacoraVisitasDetalle bitacoraVisitasDetalle);
    List<VistaClientesBitacora> findAllByIdgiraAndCia(int id, int cia);
    int cambiarBitacora(BitacoraVisitas bitacoraVisitas,int idgira, int cia);
    int obtenerBitacoraActiva(int idgira, int cia);

    List<VistaVendedorGiraBitacora> findAllByIdAndCia(int id, int cia);
}
