package com.pizzati.clientes.services;

import com.pizzati.clientes.entity.dao.DatosGuardado;
import com.pizzati.clientes.entity.dao.InformacionPedido;
import com.pizzati.clientes.entity.dao.PedidoResponse;
import com.pizzati.clientes.entity.dao.ProductoSolicitudTh;
import com.pizzati.clientes.entity.vistas.VistaEstadoPedido;
import com.pizzati.clientes.entity.vistas.VistaEstadoPedidoDetalle;
import com.pizzati.clientes.utilities.EstadosPedido;
import com.pizzati.clientes.utilities.GuardarPedidoObject;
import com.pizzati.clientes.utilities.Para_retrofit;
import com.pizzati.clientes.entity.Pedido;

import java.util.ArrayList;
import java.util.List;

public interface PedidoService {
    Integer savePedido(Pedido pedido);
    Integer getUltimo();
    GuardarPedidoObject guardarPedido(Para_retrofit para_retrofit);
    List<VistaEstadoPedido> getEstadoPedido(int cia, int usuario);
    List<VistaEstadoPedido> PedidoChequeo(int cia);
    List<VistaEstadoPedidoDetalle> getEstadoPedidoDetalle(int idpedido, int cia);


    List<Pedido> findAllEstado(EstadosPedido estadosPedido, int cia);

    DatosGuardado guardarPedido(ArrayList<ProductoSolicitudTh> carrito, InformacionPedido detalleFinal, Integer cia, int idCliente);

    PedidoResponse traerFullPedido(int id, Integer cia);

//    DatosGuardado guardarPedidoSucursal(ArrayList<ProductoSolicitudTh> carrito, InformacionPedido detalleFinal, Integer cia, int idCliente);

    List<Pedido> findAllIngresadoChequeado();
}
