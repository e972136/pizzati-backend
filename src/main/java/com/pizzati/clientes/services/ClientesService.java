package com.pizzati.clientes.services;

import com.pizzati.clientes.controller.thymeleaf.PedidoSucursalThymeleafController;
import com.pizzati.clientes.entity.Clientes;
import com.pizzati.clientes.entity.dao.*;
import com.pizzati.clientes.entity.vistas.VistaClientesDisponible;
import com.pizzati.clientes.entity.vistas.VistaClientesSaldo;
import com.pizzati.clientes.utilities.ClienteRetrofit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface ClientesService {
    Page<ClientesResponse> findAllByCia(int cia, Pageable page);
//    ClientesResponse findById(Long id);
//    ClientesResponse updateClientes(Long id, ClientesRequest clientesRequest);
//    ClientesResponse saveClientes(ClientesRequest clientesRequest);
//    void deleteClientes(Long id);
    List<ClientesResponse> findAllByCia(int cia);
    Optional<ClientesResponse> findById(Long id);
    ClienteRetrofit saveCliente(ClientesReq r);
    Optional<Clientes> findClienteById(Long id);

    String SubirImagenEstablecimiento(Long id, MultipartFile file) throws IOException;
    byte[] ObtenerImagenEstablecimiento(Long idcliente) throws IOException;

    List<VistaClientesSaldo> findAllByCiaOrderByNombre(int cia);
    Optional<VistaClientesSaldo> obtenerclienteporid(Long id);

//    Page<ClientesResponse> findAllByCia(Integer cia, String busqueda, Pageable page);

    Page<ClientesResponse> findClientesCreditoByCia(Integer cia, Pageable page);

    Page<ClientesResponse> findClientesCreditoByCiaAndBusqueda(Integer cia, String busqueda, Pageable page);
    Page<ClientesListado> obtenerListadoClientes(String busqueda, int cia, Pageable page);

    List<String> obtenerGirasPorCia(int cia);

    Page<ClientesListado> obtenerListadoClientesPorGira(String busqueda, int cia, String gira, Pageable page);

    List<TablaNichoCliente> traerNichosCliente(Long id);

    ConsultaCliente obtenerInfoClientesModifica(Long idcliente, int cia);

    Page<ClientesResponse> findAllByCiaAndRtnContainingOrCiaAndNombreContaining(Integer cia, String busqueda, Pageable page);

    ClientesResponse saveClienteRtn(PedidoSucursalThymeleafController.DetalleCliente detalleCliente, Integer cia);

    boolean updateClientesWeb(Long id, ClientesWebDao clientesResponseWeb, Integer idUsuario);

    List<Clientes> findAllByIdIn(Set<Long> clientesPedido);

    Clientes findFirstByNombreAndCia(String consumidorFinal, Integer cia);

    VistaClientesDisponible findById(int id);
}
