package com.pizzati.clientes.services;

import com.pizzati.clientes.controller.thymeleaf.ClientesThymeleafController;

import java.util.ArrayList;

public interface ReciboPagoService {

    int getSiguienteRecibo(int cia);

    ClientesThymeleafController.Opciones aplicarPago(ClientesThymeleafController.ClienteReciboPago reciboPago, ArrayList<ClientesThymeleafController.DescripcionPagoItem> pagos, ArrayList<ClientesThymeleafController.FacturaPago> facturas, int cia);
}
