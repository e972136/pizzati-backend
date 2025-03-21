package com.pizzati.clientes.services;

import com.pizzati.clientes.controller.thymeleaf.ClientesThymeleafController;
import com.pizzati.clientes.entity.ReciboPago;

import java.util.ArrayList;
import java.util.List;

public interface ReciboPagoService {

    int getSiguienteRecibo(int cia);

    ClientesThymeleafController.Opciones aplicarPago(ClientesThymeleafController.ClienteReciboPago reciboPago, ArrayList<ClientesThymeleafController.DescripcionPagoItem> pagos, ArrayList<ClientesThymeleafController.FacturaPago> facturas, int cia);

    List<ReciboPago> findAllById(List<Integer> listIdRecibos);

    List<ReciboPago> findAllByIdCliente(int idcliente);

    List<ClientesThymeleafController.RecibosPagados> getRecibosPagados(int idcliente, Integer cia);
}
