package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.controller.thymeleaf.ClientesThymeleafController;
import com.pizzati.clientes.entity.*;
import com.pizzati.clientes.repository.ClientesRepository;
import com.pizzati.clientes.repository.FacturaRepository;
import com.pizzati.clientes.repository.ReciboPagoRepository;
import com.pizzati.clientes.services.ReciboPagoService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ReciboPagoServiceImpl implements ReciboPagoService {

    private final ReciboPagoRepository reciboPagoRepository;
    private final FacturaRepository facturaRepository;

    private final ClientesRepository  clientesRepository;

    public ReciboPagoServiceImpl(ReciboPagoRepository reciboPagoRepository, FacturaRepository facturaRepository, ClientesRepository clientesRepository) {
        this.reciboPagoRepository = reciboPagoRepository;
        this.facturaRepository = facturaRepository;
        this.clientesRepository = clientesRepository;
    }

    @Override
    public int getSiguienteRecibo(int cia) {
        return reciboPagoRepository.obtenerSiguienteRecibo(cia);
    }

    @Override
    public ClientesThymeleafController.Opciones aplicarPago(ClientesThymeleafController.ClienteReciboPago reciboPago, ArrayList<ClientesThymeleafController.DescripcionPagoItem> pagos, ArrayList<ClientesThymeleafController.FacturaPago> facturas, int cia) {
        /*
        guardar en las tablas de recibos y recibos_datos
        aplicar los valores a las facturas
         */

        /**
         * validar que el numero de recibo no exista
         */

        Optional<ReciboPago> reciboPagoBD = reciboPagoRepository.findBynumeroReciboAndCia(reciboPago.getNumeroRecibo(),cia);

        if(reciboPagoBD.isPresent()){
            return new ClientesThymeleafController.Opciones(
                    "error",
                    "Numero de recibo "+reciboPago.getNumeroRecibo()+" ya se ingreso en el " + reciboPagoBD.get().getFechaIngreso()
            );
        }

        /**
         * validar que al menos exista una factura y un pago
         */
        if(facturas.isEmpty() || pagos.isEmpty()){
            return new ClientesThymeleafController.Opciones(
                    "error",
                    "Debe haber al menos una factura y un pago"
            );
        }


        BigDecimal acumuladoFacturas = facturas.stream()
                .map(e -> e.montoPago())
                .reduce(BigDecimal.ZERO, (subtotal, element) -> subtotal.add(element));


        BigDecimal acumuladoPagos = pagos.stream().map(e -> e.valor())
                .reduce(BigDecimal.ZERO, (subtotal, element) -> subtotal.add(element));

        /**
         * validar que los montos sean los correctos
         */

        BigDecimal diferencia = acumuladoFacturas.subtract(acumuladoPagos);
        if(diferencia.doubleValue()!=0.0){
            return new ClientesThymeleafController.Opciones(
                    "error",
                    "Los valores de los pagos y las facturas no cierran por L"+diferencia
            );
        }

        /**
         * guardar en las tablas:
         *
         * recibopago
         * recibopago_datos
         * detalle_recibopago
         *
         */


        /**
         * guardar recibo pago
         */
        String descripcion = (reciboPago.getDescripcion().isEmpty())?"vacio":reciboPago.getDescripcion();

        ReciboPago reciboPagoAGuardar = new ReciboPago(
              0,
              reciboPago.getNumeroRecibo(),
              0,
                LocalDate.parse(reciboPago.getFechaRecibo()),
                descripcion,
                Integer.valueOf(reciboPago.getClienteId()),
                Integer.valueOf(reciboPago.getVendedorId()),
                cia,
                acumuladoFacturas,
                LocalDate.now(),
                1,
                BigDecimal.ZERO,
                acumuladoFacturas
        );
        System.out.println(reciboPagoAGuardar);


        /**
         * guardar recibo pago datos
         */
        int reciboPagoId = reciboPagoAGuardar.getId();
        ArrayList<ReciboPagoDatos> ingresoPago = new ArrayList<>();

        for(ClientesThymeleafController.DescripcionPagoItem p:pagos){
            ReciboPagoDatos temp = new ReciboPagoDatos(
                    0,
                    reciboPagoId,
                    p.tipoPago(),
                    p.referencia(),
                    p.banco(),
                    p.cuenta(),
                    p.observacion(),
                    1,
                    cia,
                    p.valor(),
                    LocalDate.parse(p.fechaPago()),
                    LocalDateTime.now()
            );
            ingresoPago.add(temp);
        }

        System.out.println(ingresoPago);


        /**
         * guardar recobopagodetalle
         */
        ArrayList<ReciboPagoDetalle> ingresoFacturas = new ArrayList<>();
        ArrayList<Long> allIdFactura = new ArrayList<>();



        for(ClientesThymeleafController.FacturaPago f: facturas){
            allIdFactura.add(f.idFactura());
            ReciboPagoDetalle temp = new ReciboPagoDetalle(
                    0,
                    reciboPagoId,
                    Integer.valueOf(f.idFactura()+""),
                    f.montoPago(),
                    f.saldoAnterior(),
                    f.saldo(),
                    cia,
                    1,
                    LocalDate.now(),
                    BigDecimal.ZERO,
                    f.montoPago()
            );
            ingresoFacturas.add(temp);
        }

        System.out.println(ingresoFacturas);

        /**
         * actualizar montos de facturas
         */
        Map<Long, Factura> collect = facturaRepository.findAllById(allIdFactura).stream().collect(Collectors.toMap(e -> e.getId(), Function.identity()));
        System.out.println(collect);

        for(ClientesThymeleafController.FacturaPago f: facturas){

            Factura factura = collect.get(f.idFactura());


            factura.setSaldo(f.saldo());
            if(f.saldo().doubleValue()==0.0){
                factura.setEstado(3);
                factura.setFechapago(new Date());
            }else{
                factura.setEstado(2);
            }
        }

        System.out.println(collect);


        /**
         * actualizar saldos de clientes
         */
        BigDecimal bigDecimal = facturaRepository.saldoPorCliente(Integer.valueOf(reciboPago.getClienteId()));
        System.out.println(bigDecimal);

        Clientes cliente = clientesRepository.findById(Long.valueOf(reciboPago.getClienteId())).get();
        cliente.setSaldo(bigDecimal);
        clientesRepository.save(cliente);

//        INSERT INTO `recibopago`(`numero_recibo`, `tipo`, `fecha`, `descripcion`, `idcliente`, `idvendedor`, `cia`, `total`, `fechaingreso`, `estado`, `abono_interes`, `gtotal`)
//        VALUES ('" + recibo.nrecibo.getText() + "','" + tip + "','" + Date_Format.format(recibo.fecha.getDate()) + "','" + recibo.descripcion.getText() + "','" + recibo.codcliente.getText() + "','" + ven.getId() + "','" + ControlSoftware.cia + "','" + recibo.gtotal.getText() + "','" + LocalDateTime.now() + "','1'," + interes1 + "," + (monto1 + interes1) + ")", "SELECT @@IDENTITY AS 'id'");

        return new ClientesThymeleafController.Opciones("exito","exito");
    }
}
