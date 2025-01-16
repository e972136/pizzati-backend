package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.*;
import com.pizzati.clientes.entity.dao.*;
import com.pizzati.clientes.entity.vistas.*;
import com.pizzati.clientes.repository.VistaEstadoPedidoDetalleRepository;
import com.pizzati.clientes.repository.VistaEstadoPedidoRepository;
import com.pizzati.clientes.services.*;
import com.pizzati.clientes.utilities.EstadosPedido;
import com.pizzati.clientes.utilities.GuardarPedidoObject;
import com.pizzati.clientes.utilities.LoggerColor;
import com.pizzati.clientes.utilities.Para_retrofit;
import com.pizzati.clientes.repository.PedidoRepository;
import com.zaxxer.hikari.HikariDataSource;
import com.zaxxer.hikari.HikariPoolMXBean;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static com.pizzati.clientes.utilities.MetodosGenerales.cambioFormatoAEstandar;
import static com.pizzati.clientes.utilities.MetodosGenerales.valoresFactura;

import org.slf4j.LoggerFactory;

@Service
public class PedidoServiceImpl implements PedidoService {
    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));
    private final PedidoRepository pedidoRepository;
    private final VistaEstadoPedidoRepository vistaEstadoPedidoRepository;
    private final VistaEstadoPedidoDetalleRepository vistaEstadoPedidoDetalleRepository;
    private final JdbcTemplate jdbcTemplate;

    private final VendedorService vendedorService;

    private final ProductoService productoService;
    private final PedidoDetalleService pedidoDetalleService;
    private final ClientesService clientesService;
    private final UsuarioService usuarioService;
    private final CompanyService companyService;
    private final DescripcionesObligatoriasService descripcionesObligatoriasService;


    public PedidoServiceImpl(PedidoRepository pedidoRepository, VistaEstadoPedidoRepository vistaEstadoPedidoRepository, VistaEstadoPedidoDetalleRepository vistaEstadoPedidoDetalleRepository, JdbcTemplate jdbcTemplate, VendedorService vendedorService, ProductoService productoService, PedidoDetalleService pedidoDetalleService, ClientesService clientesService, UsuarioService usuarioService, CompanyService companyService, DescripcionesObligatoriasService descripcionesObligatoriasService) {
        this.pedidoRepository = pedidoRepository;
        this.vistaEstadoPedidoRepository = vistaEstadoPedidoRepository;
        this.vistaEstadoPedidoDetalleRepository = vistaEstadoPedidoDetalleRepository;
        this.jdbcTemplate = jdbcTemplate;
        this.vendedorService = vendedorService;
        this.productoService = productoService;
        this.pedidoDetalleService = pedidoDetalleService;

        this.clientesService = clientesService;
        this.usuarioService = usuarioService;
        this.companyService = companyService;
        this.descripcionesObligatoriasService = descripcionesObligatoriasService;
    }

    @Override
    public Integer savePedido(Pedido pedido) {
        Pedido save = pedidoRepository.save(pedido);
        return save.getId();
    }

    @Override
    public Integer getUltimo() {
        if (pedidoRepository.maxvalue() == null)
            return 1;
        else return pedidoRepository.maxvalue();
    }

    @Override
    public GuardarPedidoObject guardarPedido(Para_retrofit para_retrofit) {
        GuardarPedidoObject guardarPedidoObject = new GuardarPedidoObject();
        Para_retrofit p = para_retrofit;
        Pedido pedido = p.getPedido();
        Long clienteid = Long.parseLong("" + pedido.getIdcliente());
        VistaClientesSaldo vcs = clientesService.obtenerclienteporid(clienteid).get();
        VistaClientesDisponible vcd =clientesService.findById(pedido.getIdcliente());
        List<PedidoDetalle> pedidoDetalle = p.getPedidoDetalle();
        List<PedidoDetalle> newPedidoDetalles = new ArrayList<>();

        for (PedidoDetalle pd : pedidoDetalle) {
            ProductoResponse producto_en_pedido_detalle = productoService.findById(pd.getIdproducto());
            if ( pedido.getTipo()!=1 && !(producto_en_pedido_detalle.getIdregalar() == null) && !(producto_en_pedido_detalle.getCantidadregalar() == null)  && !(producto_en_pedido_detalle.getRequisito() == null)) {
                String[] ar = producto_en_pedido_detalle.getIdregalar().split(",");
                for (int i = 0; i < ar.length; i++) {
                    if (!ar[i].equals("0")) {
                        boolean bandera=false;
                        for (int j = 0; j < pedidoDetalle.size(); j++) {
                            if(pedidoDetalle.get(j).getIdproducto()==Integer.parseInt(ar[i])){
                                bandera=true;
                            }
                        }
                        String[] cantidad_regalar = producto_en_pedido_detalle.getCantidadregalar().split(",");
                        String[] requisito = producto_en_pedido_detalle.getRequisito().split(",");
                        if (cantidad_regalar.length == requisito.length && requisito.length==ar.length && !bandera) {
                            ProductoResponse producto_a_regalar = productoService.findById(Integer.parseInt("" + ar[i]));
                            if ((pd.getCantidad().doubleValue() >= Double.parseDouble(requisito[i]))) {
                                Double multiplicador = Math.floor(pd.getCantidad().doubleValue() / Double.parseDouble(requisito[i]));

                                if ((producto_a_regalar.getExistencia() - producto_a_regalar.getReserva()) > 0) {
                                    producto_en_pedido_detalle.setObservacion(producto_en_pedido_detalle.getObservacion()+" Producto con promoción");
                                    boolean band1=false;
                                    int indx=-1;
                                    for(int ij=0; ij<newPedidoDetalles.size();ij++){
                                        if(newPedidoDetalles.get(ij).getIdproducto()==Integer.parseInt(ar[i])){
                                            band1=true;
                                            indx=i;
                                        }
                                    }
                                    if(band1==true){
                                        BigDecimal v=new BigDecimal(multiplicador).multiply(new BigDecimal(Double.parseDouble(cantidad_regalar[i])));
                                        newPedidoDetalles.get(indx).setCantidad((newPedidoDetalles.get(indx).getCantidad()).add(v));
                                        if (newPedidoDetalles.get(indx).getCantidad().doubleValue() > (producto_a_regalar.getExistencia() - producto_a_regalar.getReserva())) {
                                            newPedidoDetalles.get(indx).setCantidad(new BigDecimal((producto_a_regalar.getExistencia() - producto_a_regalar.getReserva())));
                                        }
                                    }else{
                                    PedidoDetalle pd1 = new PedidoDetalle();
                                    pd1.setId(0);
                                    pd1.setIdpedido(1);
                                    pd1.setCia(pedido.getCia());
                                    pd1.setIdproducto(Integer.parseInt(ar[i]));
                                    pd1.setTotal(new BigDecimal(0.00));
                                    pd1.setCantidad(new BigDecimal(multiplicador).multiply(new BigDecimal(Double.parseDouble(cantidad_regalar[i]))));
                                    if (pd1.getCantidad().doubleValue() > (producto_a_regalar.getExistencia() - producto_a_regalar.getReserva())) {
                                        pd1.setCantidad(new BigDecimal((producto_a_regalar.getExistencia() - producto_a_regalar.getReserva())));
                                    }
                                    pd1.setIdusuario(pedido.getIdusuario());
                                    pd1.setEstado(1);
                                    pd1.setPrecioinicialp(new BigDecimal(0));
                                    pd1.setPorcentajedescuento(new BigDecimal(0));
                                    pd1.setPreciovendido(new BigDecimal(0));
                                    pd1.setPrecioElegido(0);
                                    pd1.setCosto(producto_a_regalar.getPreciocompra());
                                    pd1.setObservacion("producto regalía");
                                    pd1.setPreciounitario(producto_a_regalar.getPrecio1());
                                    newPedidoDetalles.add(pd1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        pedidoDetalle.addAll(newPedidoDetalles);
        System.err.println(pedidoDetalle.size());

        if (pedidoDetalle.size() > companyService.findById(pedido.getCia()).getLimiteci() && pedido.getTipo() == 0) {
            guardarPedidoObject.setCadena("No se puede enviar este pedido; el pedido contiene mas items de los permitidos");
            return guardarPedidoObject;
        }
        if (pedidoDetalle.size() > companyService.findById(pedido.getCia()).getLimitefac() && pedido.getTipo() == 1) {
            guardarPedidoObject.setCadena("No se puede enviar este pedido; el pedido contiene mas items de los permitidos");
            return guardarPedidoObject;
        }
        if (vcd.getDisponible().doubleValue() < pedido.getTotal().doubleValue() && pedido.getCondicionpago() == 0) {
            Double excendencia = pedido.getTotal().doubleValue() - (vcd.getDisponible().doubleValue());
            guardarPedidoObject.setCadena("No se puede enviar este pedido; el límite de crédito se excedió por: " + excendencia);
            return guardarPedidoObject;
        }
        List<VistaProductosDisponibles> vistaProductosDisponibles = productoService.findAllByCia(pedido.getCia());
        List<VistaProductosDisponibles> collect = vistaProductosDisponibles.stream().filter(c -> {
            for (PedidoDetalle pd : pedidoDetalle) {
                if (pd.getIdproducto() == c.getId()) {
                    return true;
                }
            }
            return false;
        }).collect(Collectors.toList());
        //añadir regalía

        ////
        log.infoRed("la lista grande mide: " + collect.size());
        if (collect.size() == 0) {
            guardarPedidoObject.setCadena("No hay existencia de ningun producto de los solicitados");
            return guardarPedidoObject;
        }
        if (collect.size() != pedidoDetalle.size()) {
            String codigos = "No hay existencia suficiente de los siguientes códigos\n";
            for (int i = 0; i < pedidoDetalle.size(); i++) {
                boolean bandera = false;
                for (int j = 0; j < collect.size(); j++) {
                    if (pedidoDetalle.get(i).getIdproducto() == collect.get(j).getId()) {
                        bandera = true;
                        if (pedidoDetalle.get(i).getCantidad().doubleValue() > collect.get(j).getExistenciatotal()) {
                            codigos += collect.get(j).getCodigo() + ", solo hay: " + collect.get(j).getExistenciatotal() + "\n";
                        }
                    }
                }
                if (bandera == false) {
                    codigos += productoService.findById(pedidoDetalle.get(i).getIdproducto()).getCodigo() + ", no hay existencia\n";
                }
            }
            guardarPedidoObject.setCadena(codigos);
            return guardarPedidoObject;
        }
        if (collect.size() == pedidoDetalle.size()) {
            log.infoRed("entro a igual lista");
            boolean banderaentra = false;
            String codigos = "No hay existencia suficiente de los siguientes códigos\n";
            for (int i = 0; i < pedidoDetalle.size(); i++) {
                boolean bandera = false;
                for (int j = 0; j < collect.size(); j++) {
                    if (pedidoDetalle.get(i).getIdproducto() == collect.get(j).getId()) {
                        bandera = true;
                        if (pedidoDetalle.get(i).getCantidad().doubleValue() > collect.get(j).getExistenciatotal()) {
                            codigos += collect.get(j).getCodigo() + ", solo hay: " + collect.get(j).getExistenciatotal() + "\n";
                            banderaentra = true;
                        }
                    }
                }
                if (bandera == false) {
                    codigos += productoService.findById(pedidoDetalle.get(i).getIdproducto()).getCodigo() + ", no hay existencia\n";
                    banderaentra = true;
                }
            }
            if (banderaentra) {
                guardarPedidoObject.setCadena(codigos);
                return guardarPedidoObject;
            }
        }
        int ultimo = getUltimo();
        pedido.setFechaorden(new Date());
        pedido.setNumeroorden(ultimo);
        pedido.setFechaingreso(LocalDateTime.now());
        pedido.setIdvendedor(usuarioService.getIdVendedor(pedido.getIdusuario()).getVendedorid());
        log.infoGreen("Idvendedor:" + pedido.getIdvendedor());
        Integer integer = savePedido(pedido);
        for (PedidoDetalle pd : pedidoDetalle) {
            pd.setIdpedido(integer);
            if (productoService.findById(pd.getIdproducto()).getDescuento().doubleValue() > 0) {
                ProductoResponse pr = productoService.findById(pd.getIdproducto());
                pd.setPrecioinicialp(pr.getPrecioinicial());
                pd.setPorcentajedescuento(pr.getDescuento());

            }
            pd.setFechadetalle(new Date());
        }
        List<Integer> presponse = pedidoDetalleService.saveDetallePedido(pedidoDetalle);
        for (Integer pr : presponse
        ) {
            log.info("pr:" + pr);
        }
        String x = "ok";
        guardarPedidoObject.setCadena(x);
        guardarPedidoObject.setNumeropedido(ultimo);
        guardarPedidoObject.setIdpedido(integer);
        HikariDataSource hikariDataSource = (HikariDataSource) jdbcTemplate.getDataSource();
        HikariPoolMXBean poolMXBean = hikariDataSource.getHikariPoolMXBean();
        int conexionesActivas = poolMXBean.getActiveConnections();
        log.infoRed("conexionesActivas:" + conexionesActivas);
        return guardarPedidoObject;
    }

    @Override
    public List<VistaEstadoPedido> getEstadoPedido(int cia, int usuario) {
        return vistaEstadoPedidoRepository.findAllByCiaAndUsuarioOrderByFechaDesc(cia, usuario);
    }
    @Override
    public List<VistaEstadoPedido> PedidoChequeo(int cia) {
        return vistaEstadoPedidoRepository.findAllByCiaOrderByFechaDesc(cia);
    }

    @Override
    public List<VistaEstadoPedidoDetalle> getEstadoPedidoDetalle(int idpedido, int cia) {
        return vistaEstadoPedidoDetalleRepository.findAllByIdpedidoAndCia(idpedido, cia);
    }

    @Override
    public List<Pedido> findAllEstado(EstadosPedido estadosPedido, int cia) {
        return pedidoRepository.findAllByEstadoAndCiaOrderByIdDesc(estadosPedido.getVal(), cia);
    }

    @Override
    public DatosGuardado guardarPedido(ArrayList<ProductoSolicitudTh> carrito, InformacionPedido detalleFinal, Integer cia, int idCliente) {

        ArrayList<String> error = new ArrayList<>();

        int idUsuario = usuarioService.comprobacionUsuario(detalleFinal.getUsuario(), detalleFinal.getClave(), cia);
        if (idUsuario == -1) {
            error.add("Problema autenticacion! Usuario o clave incorrecto.");
            return new DatosGuardado(0, 0, 0, error);
        }

        BigDecimal total = carrito.stream().map(e -> e.total()).reduce(BigDecimal.ZERO, (st, ele) -> st.add(ele));


        if (idCliente == 0) {
            idCliente = 1;
        } else {
            //validar disponibilidad de plata
            Optional<Clientes> byId = clientesService.findClienteById((long) idCliente);
            if (byId.isEmpty()) {
                error.add("Cliente no se encuentra!");
                return new DatosGuardado(0, 0, 0, error);
            }
            if (byId.get().getEstado() == 0) {
                error.add("Cliente no puede facturar!");
                return new DatosGuardado(0, 0, 0, error);
            }
        }


        Vendedor vendedor = new Vendedor();
        vendedor.setId(detalleFinal.getIdVendedor());

        ValoresFactura v = valoresFactura(total);

        Pedido p = Pedido.of(
                0,
                this.getUltimo(),
                detalleFinal.getTipoCompra(),
                cia,
                idCliente,
                detalleFinal.getIdVendedor(),
                v.subTotal(),
                v.isv(),
                total,
                new Date(),
                LocalDateTime.now(),
                idUsuario,
                "",
                Integer.parseInt(detalleFinal.getCondicionpago()),
                1,
                0,
                detalleFinal.getNombreCliente(), null, "", ""
        );

        Pedido pedidoGuardado = pedidoRepository.save(p);

        List<PedidoDetalle> list = carrito.stream().map(c ->
                PedidoDetalle.of(
                        0,
                        pedidoGuardado.getId(),
                        c.idProducto(),
                        c.codigoProducto(),
                        BigDecimal.valueOf(c.cantidad()),
                        c.precioCompra(),
                        c.precioVendido(),
                        c.precioElegido(),
                        c.precioCompra(),
                        c.total(),
                        new Date(),
                        idUsuario,
                        c.obs(),
                        1,
                        cia, null, null
                )
        ).toList();

        /*Almacenar pedido detalle*/
        pedidoDetalleService.saveDetallePedido(list);

        /*Almacenar las observaciones obligatorias*/
        descripcionesObligatoriasService.saveObservacionesObligatorias(list);

        return new DatosGuardado(pedidoGuardado.getId(), 1, cia, new ArrayList<>());
    }

    @Override
    public PedidoResponse traerFullPedido(int id, Integer cia) {
        Pedido pedido = pedidoRepository.findById(id).get();

        Vendedor vendedor = vendedorService.findById(pedido.getIdvendedor());

        List<PedidoResponse.PedidoDetalleResponse> list = pedidoDetalleService.getDetallesPorPedido(id, cia)
                .stream()
                .map(p -> new PedidoResponse.
                        PedidoDetalleResponse(p.getIdproducto(), p.getCodigoProducto(), p.getCantidad(), cambioFormatoAEstandar(p.getPreciovendido().toString()), cambioFormatoAEstandar(p.getTotal().toString())))
                .toList();
        return new PedidoResponse(
                pedido.getId(),
                pedido.getNumeroorden(),
                pedido.getNombrereferencia(),
                vendedor.getNombreVendedor(),
                pedido.getFechaorden().toString(),
                cambioFormatoAEstandar(pedido.getSubtotal().toString()),
                cambioFormatoAEstandar(pedido.getIsv().toString()),
                cambioFormatoAEstandar(pedido.getTotal().toString()),
                list);
    }

//    @Override
//    public DatosGuardado guardarPedidoSucursal(ArrayList<ProductoSolicitudTh> carrito, InformacionPedido detalleFinal, Integer cia, int idCliente) {
//        ArrayList<String> error = new ArrayList<>();
//
//        int idUsuario = usuarioService.comprobacionUsuario(detalleFinal.getUsuario(), detalleFinal.getClave(), cia);
//        if (idUsuario == -1) {
//            error.add("Problema autenticacion!");
//            return new DatosGuardado(0, 0, 0, error);
//        }
//
//        BigDecimal total = carrito.stream().map(e -> e.total()).reduce(BigDecimal.ZERO, (st, ele) -> st.add(ele));
//
//
//        if (idCliente == 0) {
//            idCliente = 1;
//        } else {
//            //validar disponibilidad de plata
//            Optional<Clientes> byId = clientesService.findClienteById((long) idCliente);
//            if (byId.isEmpty()) {
//                error.add("Cliente no se encuentra!");
//                return new DatosGuardado(0, 0, 0, error);
//            }
//            if (byId.get().getEstado() == 0) {
//                error.add("Cliente no puede facturar, esta inactivo!");
//                return new DatosGuardado(0, 0, 0, error);
//            }
//        }
//
//
//        Vendedor vendedor = new Vendedor();
//        vendedor.setId(detalleFinal.getIdVendedor());
//
//        ValoresFactura v = valoresFactura(total);
//
//        Pedido p = Pedido.of(
//                0,
//                this.getUltimo(),
//                detalleFinal.getTipoCompra(),
//                cia,
//                idCliente,
//                detalleFinal.getIdVendedor(),
//                v.subTotal(),
//                v.isv(),
//                total,
//                new Date(),
//                LocalDateTime.now(),
//                idUsuario,
//                "",
//                Integer.parseInt(detalleFinal.getCondicionpago()),
//                1,
//                0,
//                detalleFinal.getNombreCliente(), null, "", ""
//        );
//
//        Pedido save = pedidoRepository.save(p);
//
//        List<PedidoDetalle> list = carrito.stream().map(c ->
//                PedidoDetalle.of(
//                        0,
//                        save.getId(),
//                        c.idProducto(),
//                        c.codigoProducto(),
//                        BigDecimal.valueOf(c.cantidad()),
//                        c.precioCompra(),
//                        c.precioVendido(),
//                        c.precioElegido(),
//                        c.precioCompra(),
//                        c.total(),
//                        new Date(),
//                        idUsuario,
//                        c.obs(),
//                        1,
//                        cia, null, null
//                )
//        ).toList();
//
//        pedidoDetalleService.saveDetallePedido(list);
//
//
//        return new DatosGuardado(save.getId(), 1, cia, new ArrayList<>());
//    }

    @Override
    public List<Pedido> findAllIngresadoChequeado() {
        return pedidoRepository.findAllByEstadoOrEstado(EstadosPedido.INGRESADO.getVal(),EstadosPedido.CHEQUEADO.getVal());
    }
}

