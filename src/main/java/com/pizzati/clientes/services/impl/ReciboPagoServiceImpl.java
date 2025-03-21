package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.controller.thymeleaf.ClientesThymeleafController;
import com.pizzati.clientes.entity.*;
import com.pizzati.clientes.repository.*;
import com.pizzati.clientes.services.FacturaService;
import com.pizzati.clientes.services.ReciboPagoDetalleService;
import com.pizzati.clientes.services.ReciboPagoService;
import com.pizzati.clientes.services.VendedorService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.pizzati.clientes.utilities.MetodosGenerales.cambioFormatoAEstandar;
import static java.util.Objects.isNull;

@Service
public class ReciboPagoServiceImpl implements ReciboPagoService {

    private final VendedorService vendedorService;
    private final ReciboPagoRepository reciboPagoRepository;
    private final ReciboPagoDatosRepository reciboPagoDatosRepository;
    private final ReciboPagoDetalleRepository reciboPagoDetalleRepository;
    private final ReciboPagoDetalleService reciboPagoDetalleService;
    private final FacturaRepository facturaRepository;

    private final FacturaService facturaService;

    private final ClientesRepository  clientesRepository;

    public ReciboPagoServiceImpl(VendedorService vendedorService,
                                 ReciboPagoRepository reciboPagoRepository,
                                 ReciboPagoDatosRepository reciboPagoDatosRepository,
                                 ReciboPagoDetalleRepository reciboPagoDetalleRepository,
                                 ReciboPagoDetalleService reciboPagoDetalleService,
                                 FacturaRepository facturaRepository,
                                 FacturaService facturaService,
                                 ClientesRepository clientesRepository) {
        this.vendedorService = vendedorService;
        this.reciboPagoRepository = reciboPagoRepository;
        this.reciboPagoDatosRepository = reciboPagoDatosRepository;
        this.reciboPagoDetalleRepository = reciboPagoDetalleRepository;
        this.reciboPagoDetalleService = reciboPagoDetalleService;
        this.facturaRepository = facturaRepository;
        this.facturaService = facturaService;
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
//        System.out.println(reciboPagoAGuardar);
        reciboPagoAGuardar = reciboPagoRepository.save(reciboPagoAGuardar);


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

//        System.out.println(ingresoPago);
        reciboPagoDatosRepository.saveAll(ingresoPago);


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

        reciboPagoDetalleRepository.saveAll(ingresoFacturas);
//        System.out.println(ingresoFacturas);

        /**
         * actualizar montos de facturas
         */
        Map<Long, Factura> collect = facturaRepository.findAllById(allIdFactura).stream().collect(Collectors.toMap(e -> e.getId(), Function.identity()));
//        System.out.println(collect);

        for(ClientesThymeleafController.FacturaPago f: facturas){

            Factura factura = collect.get(f.idFactura());


            factura.setSaldo(f.saldo());
            if(f.saldo().doubleValue()==0.0){
                factura.setEstado(3);
                factura.setFechapago(new Date());
            }else{
                factura.setEstado(2);
            }
            facturaRepository.save(factura);
        }

//        System.out.println(collect);


        /**
         * actualizar saldos de clientes
         */
        BigDecimal bigDecimal = facturaRepository.saldoPorCliente(Integer.valueOf(reciboPago.getClienteId()));
        System.out.println(bigDecimal);

        Clientes cliente = clientesRepository.findById(Long.valueOf(reciboPago.getClienteId())).get();
        cliente.setSaldo(bigDecimal);
        cliente = clientesRepository.save(cliente);
        System.out.println(cliente.getSaldo());


        return new ClientesThymeleafController.Opciones("exito","Pago logrado con exito");
    }

    @Override
    public List<ReciboPago> findAllById(List<Integer> listIdRecibos) {
        return reciboPagoRepository.findAllById(listIdRecibos);
    }

    @Override
    public List<ReciboPago> findAllByIdCliente(int idcliente) {
        return reciboPagoRepository.findAllByIdCliente(idcliente);
    }

    public List<ClientesThymeleafController.RecibosPagados> getRecibosPagados(int idcliente, Integer cia) {
        /**
         * Obtener vendedores
         */
        Map<Integer, String> vendedores = vendedorService.findAllByCia(cia).stream().collect(Collectors.toMap(Vendedor::getId, Vendedor::getNombreVendedor));


        /**
         * Obtener todos los recibos de pago por cliente
         */
        List<ReciboPago> historialRecibosDB = findAllByIdCliente(idcliente);

        Collections.reverse(historialRecibosDB);

        /**
         * Obtener los id de los recibos
         */
        List<Integer> listRecibos = historialRecibosDB.stream().map(e -> e.getId()).toList();


        /**
         * obtener todos los reciboDetalle de cada recibo
         */
        List<ReciboPagoDetalle> allByIdRecibo = reciboPagoDetalleService.findAllByIdRecibo(listRecibos);
        Map<Integer, List<ReciboPagoDetalle>> collect = allByIdRecibo
                .stream()
                .collect(Collectors.groupingBy(ReciboPagoDetalle::getIdRecibo));

        /**
         * Obtener todos los numero de factura
         */
        List<Long> facturasId = allByIdRecibo.stream().map(e->Long.valueOf(e.getIdFactura())).toList();

        Map<Long, Factura> facturas = facturaService.findAllByIdIn(facturasId)
                .stream()
                .collect(Collectors.toMap(Factura::getId, Function.identity()));

        List<ClientesThymeleafController.RecibosPagados> historialRecibos = new ArrayList<>();

        /**
         * agrupar y transformar
         */
        //System.out.println("collect:"+collect);
        historialRecibosDB.forEach(e -> {
            /**
             * Asignar los numero de factura
             */
            List<ReciboPagoDetalle> obtenerFacturas = collect.get(e.getId());

            //System.out.println("e:"+ obtenerFacturas);

            List<ClientesThymeleafController.facturasPagadasRecibo> reciboPagoDetalles = new ArrayList<>();

            if(!isNull(obtenerFacturas)){
                reciboPagoDetalles = obtenerFacturas.stream()
                        .map(i->new ClientesThymeleafController.facturasPagadasRecibo(
                                facturas.getOrDefault(Long.valueOf(i.getIdFactura()),new Factura()).getNumeroFactura(),
                                cambioFormatoAEstandar(i.getSaldoAnterior()+""),
                                cambioFormatoAEstandar(i.getAbono()+""),
                                cambioFormatoAEstandar(i.getNuevoSaldo()+"")
                        )).toList();
            }

            historialRecibos.add(
                    new ClientesThymeleafController.RecibosPagados(
                            e.getNumeroRecibo() + "",
                            e.getDescripcion() + "",
                            vendedores.getOrDefault(e.getIdVendedor(),"---"),
                            cambioFormatoAEstandar(e.getTotal() + ""),
                            e.getFechaIngreso() + "",
                            reciboPagoDetalles
                    ));
        });
        return historialRecibos;
    }
}
