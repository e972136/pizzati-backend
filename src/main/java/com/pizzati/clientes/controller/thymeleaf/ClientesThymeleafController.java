package com.pizzati.clientes.controller.thymeleaf;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pizzati.clientes.entity.*;
import com.pizzati.clientes.entity.dao.*;
import com.pizzati.clientes.entity.vistas.VistaClientesSaldo;
import com.pizzati.clientes.repository.CuentaRepositery;
import com.pizzati.clientes.services.*;
import com.pizzati.clientes.utilities.LoggerColor;
import com.pizzati.clientes.utilities.TipoMensaje;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.servlet.http.HttpServletRequest;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.pizzati.clientes.utilities.MetodosGenerales.cambioFormatoAEstandar;
import static com.pizzati.clientes.utilities.MetodosGenerales.valoresFactura;
import static com.pizzati.clientes.utilities.MetodosGeneralesWeb.mensajeErrorDetalle;
import static java.util.Objects.isNull;

@Controller
@RequestMapping("/cliente")
public class ClientesThymeleafController {
    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));
    private final CompanyService companyService;
    private final ClientesService clientesservice;
    private final VendedorService vendedorService;

    private final ReciboPagoService reciboPagoService;
    private final TablasService tablasService;

    private final BancoService bancoService;

    private final CuentaRepositery cuentaRepositery;
    private final GiraService giraService;

    private final DepartamentoService departamentoService;

    private final CiudadeService ciudadeService;

    private final FacturaService facturaService;

    private final ReciboPagoDetalleService reciboPagoDetalleService;

    public ClientesThymeleafController(CompanyService companyService, ClientesService clientesservice, VendedorService vendedorService, ReciboPagoService reciboPagoService, TablasService tablasService, BancoService bancoService, CuentaRepositery cuentaRepositery, GiraService giraService, DepartamentoService departamentoService, CiudadeService ciudadeService, FacturaService facturaService, ReciboPagoDetalleService reciboPagoDetalleService) {
        this.companyService = companyService;
        this.clientesservice = clientesservice;
        this.vendedorService = vendedorService;
        this.reciboPagoService = reciboPagoService;
        this.tablasService = tablasService;
        this.bancoService = bancoService;
        this.cuentaRepositery = cuentaRepositery;
        this.giraService = giraService;
        this.departamentoService = departamentoService;
        this.ciudadeService = ciudadeService;
        this.facturaService = facturaService;
        this.reciboPagoDetalleService = reciboPagoDetalleService;
    }


    @GetMapping()
    public ModelAndView inicio(
    ) {
        ModelAndView mav = new ModelAndView("./cliente/principal");
        List<Company> all = companyService.findAll();
        mav.addObject("companies", all);
        return mav;
    }

    @GetMapping("/cia")
    public ModelAndView listarClientes(
            @RequestParam(required = false) String busqueda,
            @RequestParam(required = false) String gira,
            @PageableDefault(size = 20, sort = "nombre", direction = Sort.Direction.ASC) Pageable page,
            HttpServletRequest request
    ) {
//        log.infoGreen("listarClientes");

        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/");
        }

        ModelAndView mav = new ModelAndView("./cliente/clientes-list");
//        Company company = companyService.findById(cia);
//        request.getSession().setAttribute("cia", cia);
//        request.getSession().setAttribute("ciaNombre", company.getCompany());

        Page<ClientesListado> allByCia;

        if (isNull(gira) || gira.isEmpty()) {
            allByCia = clientesservice.obtenerListadoClientes(busqueda, cia, page);
        } else {
            allByCia = clientesservice.obtenerListadoClientesPorGira(busqueda, cia, gira, page);
        }

        Map<Long, VistaClientesSaldo> infoSaldoClientes = clientesservice.findAllByCiaOrderByNombre(cia)
                .stream()
                .collect(Collectors.toMap(e -> e.getId(), Function.identity()));

        Page<ClientesListadoSaldo> map = allByCia.map(e -> ClientesListadoSaldo.fromEntity(e, infoSaldoClientes.get(Long.valueOf(e.id()))));


        List<String> giras = clientesservice.obtenerGirasPorCia(cia);

        mav.addObject("clientes", map);
        mav.addObject("giras", giras);
        mav.addObject("cia", cia);
        return mav;
    }

    @GetMapping("/borrar/factura")
    public ModelAndView eliminarDeCarrito(
            @RequestParam Long clienteid,
            @RequestParam int id,
            HttpServletRequest request
    ) {
        ArrayList<FacturaPago> carrito = obtenerListadoFacturas(request);
        if (!carrito.isEmpty() && carrito.get(id) != null) {
            carrito.remove(id);
            guardarListadoFacturas(carrito, request);
        }
        return new ModelAndView("redirect:/cliente/pago/" + clienteid);
    }

    @GetMapping("/borrar/pago")
    public ModelAndView eliminarPagoDeCarrito(
            @RequestParam Long clienteid,
            @RequestParam int id,
            HttpServletRequest request
    ) {
        ArrayList<DescripcionPagoItem> carrito = obtenerListadoPago(request);
        if (!carrito.isEmpty() && carrito.get(id) != null) {
            carrito.remove(id);
            guardarListadoPago(carrito, request);
        }
        return new ModelAndView("redirect:/cliente/pago/" + clienteid);
    }

    @PostMapping("/guardar/pago/{id}")
    public ModelAndView guardarPagoEnListado(
            @PathVariable Long id,
            @ModelAttribute DescripcionPagoSolicitud DescripcionPagoSolicitud,
            HttpServletRequest request
    ) {

        Map<String, String> metodosDePago = tablasService.findByGrupo("metodos_de_pago")
                .stream()
                .map(e -> new Opciones(e.idgrupo(), e.descripcion()))
                .collect(Collectors.toMap(Opciones::id, Opciones::opcion));

        Banco banco = bancoService.findById(DescripcionPagoSolicitud.banco);
        Cuenta cuenta = cuentaRepositery.findById(DescripcionPagoSolicitud.cuenta).get();

        ArrayList<DescripcionPagoItem> descripcionPagoItems = obtenerListadoPago(request);
        descripcionPagoItems.add(new DescripcionPagoItem(
                DescripcionPagoSolicitud.tipoPago,
                metodosDePago.getOrDefault(DescripcionPagoSolicitud.tipoPago + "", "-/-"),
                DescripcionPagoSolicitud.referencia,
                DescripcionPagoSolicitud.banco,
                banco.getNombre(),
                DescripcionPagoSolicitud.cuenta,
                cuenta.getCuenta(),
                DescripcionPagoSolicitud.valor,
                cambioFormatoAEstandar(DescripcionPagoSolicitud.valor.toString()),
                DescripcionPagoSolicitud.observacion,
                DescripcionPagoSolicitud.fechaPago
        ));


        guardarListadoPago(descripcionPagoItems, request);
        return new ModelAndView("redirect:/cliente/pago/" + id);
    }

    @PostMapping("/guardar/factura/{id}")
    public ModelAndView guardarFacturaEnListado(
            @PathVariable Long id,
            @ModelAttribute ClienteReciboPago reciboPago,
            RedirectAttributes redirectAttrs,
            HttpServletRequest request
    ) {
        ModelAndView mav = new ModelAndView("redirect:/cliente/pago/" + id);

        if (isNull(reciboPago.facturaId)) {
            return mav;
        }

        Factura facturaBd = facturaService.findFacturaId(reciboPago.facturaId);

/*
        buscar factura :D
                validar si esta apagada
                validar que no se paga de mas
 */

        BigDecimal saldo = facturaBd.getSaldo().subtract(reciboPago.montoPago);

        if (saldo.doubleValue() < 0) {
            log.infoRed("No puede pagar mas que el saldo");
            mensajeErrorDetalle(redirectAttrs, "No puede pagar mas que el saldo ", TipoMensaje.DANGER);
            return mav;
        }


        ArrayList<FacturaPago> facturaPagos = obtenerListadoFacturas(request);
        facturaPagos.add(new FacturaPago(
                reciboPago.facturaId,
                facturaBd.getNumeroFactura(),
                reciboPago.getMontoPago(),
                cambioFormatoAEstandar(reciboPago.getMontoPago().toString()),
                cambioFormatoAEstandar(saldo.toString()),
                saldo,
                facturaBd.getSaldo()
        ));
        guardarListadoFacturas(facturaPagos, request);

        return mav;
    }

    @PostMapping("/pago/{clienteid}")
    public ModelAndView pagoCierre(
            @PathVariable Long clienteid,
            @ModelAttribute ClienteReciboPago reciboPago,
            HttpServletRequest request,
            RedirectAttributes redirectAttrs
    ) {
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/");
        }

        ArrayList<DescripcionPagoItem> pagos = obtenerListadoPago(request);
        ArrayList<FacturaPago> facturas = obtenerListadoFacturas(request);
        Opciones respuesta = reciboPagoService.aplicarPago(reciboPago, pagos, facturas, cia);
        if (respuesta.id.equals("exito")) {
            mensajeErrorDetalle(redirectAttrs, respuesta.opcion, TipoMensaje.SUCCESS);
            guardarListadoPago(new ArrayList<>(), request);
            guardarListadoFacturas(new ArrayList<>(), request);
        } else {
            mensajeErrorDetalle(redirectAttrs, respuesta.opcion, TipoMensaje.DANGER);
        }

        return new ModelAndView("redirect:/cliente/pago/" + clienteid);
    }

    @GetMapping("/pago/{id}")
    public ModelAndView pagoRecibo(
            @PathVariable Long id,
            HttpServletRequest request
    ) {
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/");
        }

        Optional<Clientes> clienteById = clientesservice.findClienteById(id);

        if (clienteById.isEmpty()) {
            return new ModelAndView("redirect:/");
        }
        Clientes clientes = clienteById.get();

        int siguienteRecibo = reciboPagoService.getSiguienteRecibo(cia);

        ClienteReciboPago reciboPago = ClienteReciboPago.of(clientes, siguienteRecibo + "");

        ArrayList<FacturaPago> facturaPagos = obtenerListadoFacturas(request);
        ArrayList<DescripcionPagoItem> pagos = obtenerListadoPago(request);

        List<FacturasPorCliente> facturasClientes = facturaService.findAllByIdClienteOrderByFechafacturaDesc(id)
                .stream()
                .filter(f -> f.getSaldo().compareTo(BigDecimal.ZERO) > 0)
                .filter(c -> {
                    for (FacturaPago f : facturaPagos) {
                        if (f.idFactura == c.getId()) {
                            return false;
                        }
                    }
                    return true;
                })
                .map(FacturasPorCliente::new)
                .toList();


        BigDecimal acumuladoFacturas = facturaPagos.stream()
                .map(e -> e.montoPago)
                .reduce(BigDecimal.ZERO, (subtotal, element) -> subtotal.add(element));


        BigDecimal acumuladoPagos = pagos.stream().map(e -> e.valor)
                .reduce(BigDecimal.ZERO, (subtotal, element) -> subtotal.add(element));

        ModelAndView mav = new ModelAndView("./cliente/clientes-pago");
        List<Opciones> vendedores = vendedorService.findAllByCia(cia)
                .stream()
                .map(e -> new Opciones(e.getId() + "", e.getNombreVendedor()))
                .toList();

        List<Opciones> metodosDePago = tablasService.findByGrupo("metodos_de_pago")
                .stream()
                .map(e -> new Opciones(e.idgrupo(), e.descripcion()))
                .toList();

        List<Opciones> bancos = bancoService.findAllByCia(cia)
                .stream()
                .map(e -> new Opciones(e.getId() + "", e.getNombre()))
                .toList();

        List<Cuenta> todasCuentas = cuentaRepositery.findAll();

        mav.addObject("vendedores", vendedores);
        mav.addObject("reciboPago", reciboPago);
        mav.addObject("facturasClientes", facturasClientes);
        mav.addObject("acumuladoFacturas", cambioFormatoAEstandar(acumuladoFacturas.toString()));
        mav.addObject("acumuladoPagos", cambioFormatoAEstandar(acumuladoPagos.toString()));
        mav.addObject("acumuladoDiferencia", cambioFormatoAEstandar(acumuladoFacturas.subtract(acumuladoPagos).toString()));
        mav.addObject("DescripcionPago", DescripcionPagoSolicitud.of(clientes.getId() + ""));
        mav.addObject("metodosDePago", metodosDePago);
        mav.addObject("bancos", bancos);
        mav.addObject("todasCuentas", todasCuentas);
        mav.addObject("cuentas", new ArrayList<Opciones>());

        return mav;
    }


    @GetMapping("/editar/{id}")
    public ModelAndView editarClienteFormulario(
            @PathVariable Long id,
            HttpServletRequest request
    ) {
        log.infoRed("/editar/" + id);
        ModelAndView mav = new ModelAndView("./cliente/clientes-editar");

        ClientesWebDao clientesResponse = clientesservice.findClienteById(id)
                .map(e -> toClienteWeb(e))
                .orElse(null);

        List<Departamento> departamentos = departamentoService.findAll();
        List<Ciudad> ciudades = ciudadeService.findAllByIdDepartamento(clientesResponse.getDepartamento());
        List<Ciudad> ciudadesTodas = ciudadeService.findAll();
        List<Gira> giras = giraService.findAllByCia(clientesResponse.getCia())
                .stream().sorted(Comparator.comparing(Gira::getGira))
                .toList();


        List<FacturasPorCliente> facturasClientes = facturaService.findAllByIdClienteOrderByFechafacturaDesc(id)
                .stream()
                .map(e -> new FacturasPorCliente(e))
                .limit(20).toList();

        OptionalDouble average = facturasClientes.stream().filter(e -> e.diasPago >= 0).mapToInt(e -> e.getDiasPago()).average();
        Double diasPromedio = 0.0;
        if (average.isPresent()) {
            diasPromedio = average.getAsDouble();
        }

        BigDecimal saldoTotal = facturasClientes.stream().map(e -> new BigDecimal(e.getSaldo().replace(",", "")))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        /*
        Limpiar listado de pagos y factura
         */
        guardarListadoPago(new ArrayList<DescripcionPagoItem>(), request);
        guardarListadoFacturas(new ArrayList<FacturaPago>(), request);


        mav.addObject("giras", giras);
        mav.addObject("departamentos", departamentos);
        mav.addObject("cliente", clientesResponse);
        mav.addObject("ciudades", ciudades);
        mav.addObject("ciudadesTodas", ciudadesTodas);
        mav.addObject("facturasClientes", facturasClientes);
        mav.addObject("saldoTotal", cambioFormatoAEstandar(saldoTotal.toString()));
        mav.addObject("diasPromedio", cambioFormatoAEstandar(diasPromedio + ""));
        //guardar , guardar y regresar, regresar

        return mav;
    }

    private ClientesWebDao toClienteWeb(Clientes e) {
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        ClientesWebDao clientesWebDao = null;

        try {
            clientesWebDao = mapper.readValue(mapper.writeValueAsString(e), ClientesWebDao.class);
        } catch (JsonMappingException ex) {
            log.info(ex.toString());
//            throw new RuntimeException(ex);
        } catch (JsonProcessingException ex) {
            log.info(ex.toString());
//            throw new RuntimeException(ex);
        }
        return clientesWebDao;
    }


    @GetMapping("/venta-credito")
    public ModelAndView ventaCredito(
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable page,
            @RequestParam(required = false) String busqueda,
            HttpServletRequest request
    ) {
        log.infoRed("/venta-credito");
        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/pedido");
        }

        ModelAndView mav = new ModelAndView("./cliente/clientes-venta-credito");

        BigDecimal total = obtenerCarrito(request).stream().map(ProductoSolicitudTh::total).reduce(BigDecimal.ZERO, (st, ele) -> st.add(ele));
        ValoresFactura v = valoresFactura(total);


        Page<ClientesResponse> clientes = null;
        if (isNull(busqueda) || busqueda.isEmpty()) {
            clientes = clientesservice.findClientesCreditoByCia(cia, page);
        } else {
            clientes = clientesservice.findClientesCreditoByCiaAndBusqueda(cia, busqueda, page);
        }

        mav.addObject("vendedores", vendedorService.findAllByCia(cia));
        mav.addObject("clientes", clientes);
        mav.addObject("detalleFinal", InformacionPedido.of(null, "0", -1, 1, "", ""));
        mav.addObject("total", total);
        mav.addObject("totalFactura", cambioFormatoAEstandar(v.total().toString()));
        mav.addObject("subTotal", cambioFormatoAEstandar(v.subTotal().toString()));
        mav.addObject("isv", cambioFormatoAEstandar(v.isv().toString()));

        return mav;
    }

    @PostMapping("/guardar/{id}")
    public ModelAndView editarClienteAccion(
            @PathVariable Long id,
            @ModelAttribute("cliente") ClientesWebDao cliente,
            RedirectAttributes redirectAttrs,
            HttpServletRequest request
    ) {

        Integer idUsuario = (Integer) request.getSession().getAttribute("idUsuario");
        if (idUsuario == null) {
            return new ModelAndView("redirect:/");
        }
        log.infoRed("/guardar/" + cliente.getId());
        clientesservice.updateClientesWeb(id, cliente, idUsuario);
        mensajeErrorDetalle(redirectAttrs, "Guardado " + cliente.getNombre(), TipoMensaje.WARNING);
        return new ModelAndView("redirect:/cliente/editar/" + id);

    }

    @GetMapping("/pagos/factura/{idfactura}")
    public ModelAndView consultaPagosFacturas(
            @PathVariable Long idfactura
    ) {
        /**
         * obtener factura
         */
        Factura factura = facturaService.findById(idfactura);
        /**
         * obtener pago detallado
         */
        List<ReciboPagoDetalle> allReciboPagoDetalle = reciboPagoDetalleService.findAllByIdFactura(Integer.valueOf(idfactura + ""));
        //allReciboPagoDetalle.forEach(System.out::println);
        /**
         * obtener numeros de recibo
         */
        List<Integer> listIdRecibos = allReciboPagoDetalle.stream().map(ReciboPagoDetalle::getIdRecibo).toList();
        //listIdRecibos.forEach(System.out::println);

        Map<Integer, ReciboPago> recibos = reciboPagoService.findAllById(listIdRecibos).stream().collect(Collectors.toMap(e -> e.getId(), Function.identity()));

        /**
         * llenar salida
         */
        List<InfoRecibos> infoRecibos = new ArrayList<>();
        allReciboPagoDetalle.forEach(e -> {
            ReciboPago orDefault = recibos.getOrDefault(e.getIdRecibo(), new ReciboPago());
            infoRecibos.add(
                    new InfoRecibos(
                            orDefault.getNumeroRecibo(),
                            orDefault.getTipo() + "",
                            cambioFormatoAEstandar(e.getAbono().toString()),
                            cambioFormatoAEstandar(e.getSaldoAnterior().toString()),
                            cambioFormatoAEstandar(e.getNuevoSaldo().toString()),
                            orDefault.getFecha().toString()
                    )
            );
        });

        //infoRecibos.forEach(System.out::println);

        ModelAndView mav = new ModelAndView("./cliente/clientes-pagos-factura");

        mav.addObject("factura", InfoFactura.fromFactura(factura));
        mav.addObject("infoRecibos", infoRecibos);


        return mav;
    }

    @GetMapping("/pago/historial/{idcliente}")
    public ModelAndView verHistorialPagos(
            @PathVariable int idcliente,
            HttpServletRequest request
    ) {
        Integer idUsuario = (Integer) request.getSession().getAttribute("idUsuario");
        if (idUsuario == null) {
            return new ModelAndView("redirect:/");
        }

        Integer cia = (Integer) request.getSession().getAttribute("cia");
        ClientesResponse cliente = clientesservice.findById(Long.valueOf(idcliente)).get();

        ModelAndView mav = new ModelAndView("./cliente/clientes-historial-pagos");

        List<RecibosPagados> historialRecibos = reciboPagoService.getRecibosPagados(idcliente, cia);

        mav.addObject("historialRecibos", historialRecibos);
        mav.addObject("cliente", cliente);
        mav.addObject("fechaActual", LocalDate.now());

        return mav;
    }



    public record RecibosPagados(
            String numeroRecibo,
            String descripcion,
            String idVendedor,
            String total,
            String fechaIngreso,
            List<facturasPagadasRecibo> facturasPagadas
    ) {

    }

    public record facturasPagadasRecibo(
            String factura,
            String saldoAnterior,
            String abono,
            String nuevoSaldo
    ) {
    }


    public record InfoFactura(
            String id,
            String cia,
            String clientId,
            String tipo,
            String numeroFactura,
            String fechafactura,
            String fechapago,
            String total,
            String saldo
    ) {
        public static InfoFactura fromFactura(Factura f) {

            String fechaFactura = "";
            if (f.getFechafactura() != null) {
                fechaFactura = f.getFechafactura().toString().substring(0, 10);
            }
            String fechaPago = "1900-01-01";
            if (f.getFechapago() != null) {
                fechaPago = f.getFechapago().toString().substring(0, 10);
            }

            Long clientId = f.getCliente().getId();


            return new InfoFactura(
                    f.getId() + "",
                    f.getCia() + "",
                    clientId + "",
                    f.getTipo() + "",
                    f.getNumeroFactura(),
                    fechaFactura,
                    fechaPago,
                    cambioFormatoAEstandar(f.getTotal().toString()),
                    cambioFormatoAEstandar(f.getSaldo().toString())
            );
        }
    }

    public record InfoRecibos(
            String numeroRecibo,
            String tipo,
            String abono,
            String saldoAnterior,
            String saldoNuevo,
            String fechaPago
    ) {
    }

    private ArrayList<ProductoSolicitudTh> obtenerCarrito(HttpServletRequest request) {
        ArrayList<ProductoSolicitudTh> carrito = (ArrayList<ProductoSolicitudTh>) request.getSession().getAttribute("carrito");
        if (carrito == null) {
            carrito = new ArrayList<>();
        }
        return carrito;
    }

    private void guardarCarrito(ArrayList<ProductoSolicitudTh> carrito, HttpServletRequest request) {

        request.getSession().setAttribute("carrito", carrito);
    }

    private void guardarListadoFacturas(ArrayList<FacturaPago> pagos, HttpServletRequest request) {
        request.getSession().setAttribute("facturas", pagos);
    }

    private ArrayList<FacturaPago> obtenerListadoFacturas(HttpServletRequest request) {
        ArrayList<FacturaPago> carrito = (ArrayList<FacturaPago>) request.getSession().getAttribute("facturas");
        if (carrito == null) {
            carrito = new ArrayList<>();
        }
        return carrito;
    }

    public record FacturaPago(
            long idFactura,
            String numeroFactura,
            BigDecimal montoPago,
            String montoPagoStr,
            String saldoStr,
            BigDecimal saldo,
            BigDecimal saldoAnterior

    ) implements Serializable {
    }


    private void guardarListadoPago(ArrayList<DescripcionPagoItem> pagos, HttpServletRequest request) {
        request.getSession().setAttribute("pagos", pagos);
    }

    private ArrayList<DescripcionPagoItem> obtenerListadoPago(HttpServletRequest request) {
        ArrayList<DescripcionPagoItem> carrito = (ArrayList<DescripcionPagoItem>) request.getSession().getAttribute("pagos");
        if (carrito == null) {
            carrito = new ArrayList<>();
        }
        return carrito;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class DescripcionPagoSolicitud implements Serializable {
        String clienteId;
        Integer tipoPago;
        String referencia;
        Integer banco;
        Integer cuenta;
        BigDecimal valor;
        String observacion;
        String fechaPago;

        public static DescripcionPagoSolicitud of(String clienteId) {
            DescripcionPagoSolicitud x = new DescripcionPagoSolicitud();
            x.referencia = "vacio";
            x.clienteId = clienteId;
            x.observacion = "vacio";
            return x;
        }
    }

    public record DescripcionPagoItem(
            int tipoPago,
            String tipoPagoStr,
            String referencia,
            int banco,
            String bancoStr,
            int cuenta,
            String cuentaStr,
            BigDecimal valor,
            String valorStr,
            String observacion,
            String fechaPago
    ) implements Serializable {
    }

    @Data
    private static class FacturasPorCliente implements Serializable {
        Long id;
        String nombreVendedor;
        String fechaFactura;
        String fechaFacturaPago;
        int diasPago;
        String numeroFactura;
        String total;
        String saldo;

        public FacturasPorCliente(FacturaResponse e) {
            id = e.getId();
            nombreVendedor = e.getIdVendedor().getNombreVendedor() + "";
            numeroFactura = e.getNumeroFactura();
            fechaFactura = e.getFechafactura().toString().substring(0, 10);
            int milisecondsByDay = 86400000;
            if (!isNull(e.getFechapago())) {
                diasPago = (int) ((e.getFechapago().getTime() - e.getFechafactura().getTime()) / milisecondsByDay);
                fechaFacturaPago = e.getFechapago().toString().substring(0, 10) + "(" + diasPago + " dias)";
            } else {
                Date todayDate = new Date();
                diasPago = (int) (( todayDate.getTime() - e.getFechafactura().getTime()) / milisecondsByDay); ;
                fechaFacturaPago = "(" + diasPago + " dias sin pago)";
            }

            total = cambioFormatoAEstandar(e.getTotal().toString());
            saldo = cambioFormatoAEstandar(e.getSaldo().toString());
        }
    }

    public record Opciones(
            String id,
            String opcion
    ) implements Serializable {

    }


    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ClienteReciboPago implements Serializable {
        String clienteId;
        String nombre;
        String fechaRecibo;
        String numeroRecibo;
        String vendedorId;
        String descripcion;
        Long facturaId;
        BigDecimal montoPago;

        public static ClienteReciboPago of(Clientes c, String numeroRecibo) {
            ClienteReciboPago x = new ClienteReciboPago();
            x.clienteId = c.getId() + "";
            x.nombre = c.getNombre();
            x.fechaRecibo = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
            x.numeroRecibo = numeroRecibo;
            return x;
        }
    }

    public record ClientesListadoSaldo(
            String id,
            String nombre,
            String rtn,
            String cia,
            String ciudad,
            String departamento,
            String giraNombre,
            String vendedor,
            String saldoActual,
            int cantidadFacturasDeben
    ) implements Serializable {
        public static ClientesListadoSaldo fromEntity(
                ClientesListado clientesListado, VistaClientesSaldo vistaClientesSaldo
        ) {
            String saldoActual = "0.0";
            int cantidadFacturas = 0;
            if (!isNull(vistaClientesSaldo)) {
                saldoActual = cambioFormatoAEstandar(vistaClientesSaldo.getSaldoActual() + "");
                cantidadFacturas = vistaClientesSaldo.getCantidadFacturasDeben();
            }

            return new ClientesListadoSaldo(
                    clientesListado.id(),
                    clientesListado.nombre(),
                    clientesListado.rtn(),
                    clientesListado.cia(),
                    clientesListado.ciudad(),
                    clientesListado.departamento(),
                    clientesListado.giraNombre(),
                    clientesListado.vendedor(),
                    saldoActual,
                    cantidadFacturas
            );
        }
    }
}
