package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.BitacoraVisitas;
import com.pizzati.clientes.entity.BitacoraVisitasDetalle;
import com.pizzati.clientes.entity.vistas.VistaClientesBitacora;
import com.pizzati.clientes.entity.vistas.VistaVendedorGiraBitacora;
import com.pizzati.clientes.repository.BitacoraVisitasDetalleRepository;
import com.pizzati.clientes.repository.BitacoraVisitasRepository;
import com.pizzati.clientes.repository.VistaClientesBitacoraRepository;
import com.pizzati.clientes.repository.VistaVendedorGiraBitacoraRepository;
import com.pizzati.clientes.services.BitacoraVisitasService;
import com.pizzati.clientes.services.UsuarioService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BitacoraVisitasServiceImpl implements BitacoraVisitasService {
    private final BitacoraVisitasRepository bitacoraVisitasRepository;
    private final BitacoraVisitasDetalleRepository bitacoraVisitasDetalleRepository;
    private final VistaClientesBitacoraRepository vistaClientesBitacoraRepository;
    private final VistaVendedorGiraBitacoraRepository vistaVendedorGiraBitacoraRepository;
    private final UsuarioService usuarioService;

    public BitacoraVisitasServiceImpl(BitacoraVisitasRepository bitacoraVisitasRepository, BitacoraVisitasDetalleRepository bitacoraVisitasDetalleRepository, VistaClientesBitacoraRepository vistaClientesBitacoraRepository, VistaVendedorGiraBitacoraRepository vistaVendedorGiraBitacoraRepository, UsuarioService usuarioService) {
        this.bitacoraVisitasRepository = bitacoraVisitasRepository;
        this.bitacoraVisitasDetalleRepository = bitacoraVisitasDetalleRepository;
        this.vistaClientesBitacoraRepository = vistaClientesBitacoraRepository;
        this.vistaVendedorGiraBitacoraRepository = vistaVendedorGiraBitacoraRepository;
        this.usuarioService = usuarioService;
    }

    @Override
    public int saveBitacoraVisita(BitacoraVisitas bitacoraVisitas) {
        bitacoraVisitas.setFechainicio(LocalDateTime.now());
        bitacoraVisitas.setFechafin(null);
        bitacoraVisitas.setEstado(1);
        return bitacoraVisitasRepository.save(bitacoraVisitas).getId();
    }


    @Override
    public int saveBitacoraVisitaDetalle(BitacoraVisitasDetalle bitacoraVisitasDetalle) {
        bitacoraVisitasDetalle.setFechavisita(LocalDateTime.now());
        return bitacoraVisitasDetalleRepository.save(bitacoraVisitasDetalle).getId();
    }

    @Override
    public List<VistaClientesBitacora> findAllByIdgiraAndCia(int id, int cia) {
        return vistaClientesBitacoraRepository.findAllByIdgiraAndCia(id,cia);
    }

    @Override
    public int cambiarBitacora(BitacoraVisitas bitacoraVisitas, int idgira, int cia) {
        BitacoraVisitas sustituir = bitacoraVisitasRepository.findFirstByIdgiraAndCiaAndEstadoAndFechafinIsNullOrderByFechainicioDesc(idgira,cia,1);
        sustituir.setEstado(0);
        sustituir.setFechafin(LocalDateTime.now());
        bitacoraVisitasRepository.save(sustituir);
        return saveBitacoraVisita(bitacoraVisitas);
    }

    @Override
    public int obtenerBitacoraActiva(int idgira, int cia) {
        return bitacoraVisitasRepository.findFirstByIdgiraAndCiaAndEstadoAndFechafinIsNullOrderByFechainicioDesc(idgira,cia,1) == null ? 0: bitacoraVisitasRepository.findFirstByIdgiraAndCiaAndEstadoAndFechafinIsNullOrderByFechainicioDesc(idgira,cia,1).getId();
    }

    @Override
    public List<VistaVendedorGiraBitacora> findAllByIdAndCia(int id, int cia) {
        id=usuarioService.getIdVendedor(id).getVendedorid();
        return vistaVendedorGiraBitacoraRepository.findAllByIdvendedorAndCia(id,cia);
    }

}
