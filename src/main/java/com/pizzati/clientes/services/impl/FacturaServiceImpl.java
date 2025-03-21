package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.*;
import com.pizzati.clientes.entity.dao.InformacionPedido;
import com.pizzati.clientes.entity.dao.FacturaDetalleResponse;
import com.pizzati.clientes.entity.dao.FacturaResponse;
import com.pizzati.clientes.entity.dao.ValoresFactura;
import com.pizzati.clientes.entity.vistas.VistaFacturasPendientes;
import com.pizzati.clientes.repository.*;
import com.pizzati.clientes.services.FacturaService;
import lombok.AllArgsConstructor;
import lombok.Data;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

import static com.pizzati.clientes.utilities.MetodosGenerales.valoresFactura;

@Service
public class FacturaServiceImpl implements FacturaService {

    private final VendedorRepository vendedorRepository;

    private final FacturaRepository facturaRepository;
    private final FacturaDetalleRepository facturaDetalleRepository;
    private final VistaFacturasPendientesRepository vistaFacturasPendientesRepository;

    private final CompanyRepository companyRepository;

    public FacturaServiceImpl(VendedorRepository vendedorRepository,
                              FacturaRepository facturaRepository,
                              FacturaDetalleRepository facturaDetalleRepository,
                              VistaFacturasPendientesRepository vistaFacturasPendientesRepository,
                              CompanyRepository companyRepository) {
        this.vendedorRepository = vendedorRepository;
        this.facturaRepository = facturaRepository;
        this.facturaDetalleRepository = facturaDetalleRepository;
        this.vistaFacturasPendientesRepository = vistaFacturasPendientesRepository;
        this.companyRepository = companyRepository;
    }


    @Override
    public List<Factura> findAll(int cia) {
        return facturaRepository.findAllByCia(cia);
    }

    @Override
    public Factura findById(long facturaId) {
        return facturaRepository.findById(facturaId).get();
    }

    @Override
    public Factura findBynumerofactura(String numeroFactura, int cia) {
        return null;
    }

    @Override
    public List<FacturaResponse> findAllByIdClienteOrderByFechafacturaDesc(Long idCliente) {
        Clientes clientes = new Clientes();
        clientes.setId(idCliente);
        List<Factura> facturas = facturaRepository.findAllByClienteOrderByFechafacturaDesc(clientes);

        @SuppressWarnings("LombokBuilder") List<FacturaResponse> list = facturas.stream().map(f -> FacturaResponse.builder()
                        .id(f.getId())
                        .numeroFactura(f.getNumeroFactura())
                        .idVendedor(f.getIdVendedor())
//                .idcliente(f.getCliente())
                        .total(f.getTotal())
                        .saldo(f.getSaldo())
                        .estado(f.getEstado())
                        .fechafactura(f.getFechafactura())
                        .fechapago(f.getFechapago())
                        .build()
        ).toList();
        return list;
    }

    @Override
    public List<Factura> findAllForSales(int cia) {
        return facturaRepository.findAllByCiaOrderByIdDesc(cia);
    }

    @Override
    public Factura findFacturaId(long id) {
        return facturaRepository.findById(id).orElse(null);
    }

    @Override
    public List<FacturaDetalleResponse> findDetalleFactura(long idFactura) {
        return facturaDetalleRepository.findByIdFactura(idFactura).stream().map(FacturaDetalleResponse::fromEntity).toList();
    }

    @Override
    public ArrayList<String> guardarFactura(ArrayList<FacturaDetalleResponse> carrito, InformacionPedido detalleFinal, Integer cia) {
        BigDecimal total = carrito.stream().map(e -> new BigDecimal(e.getTotal())).reduce(BigDecimal.ZERO, (st, ele) -> st.add(ele));

        Clientes clientes = new Clientes();
        clientes.setId(1L);

        Vendedor vendedor = new Vendedor();
        vendedor.setId(detalleFinal.getIdVendedor());

        BigDecimal subTotal = total.divide(new BigDecimal("1.15"), RoundingMode.HALF_DOWN).setScale(2, RoundingMode.DOWN);
        BigDecimal impuesto = total.subtract(subTotal);

        Factura factura = new Factura(
                null,
                "1",
                1,//tipo
                cia,
                clientes,
                vendedor,
                subTotal,
                impuesto,
                total,
                new Date(),
                new Date(),
                null,
                total,
                1,
                "",
                1,
                "",
                "",
                1,
                1,
                1,
                0
        );
        Factura save = facturaRepository.save(factura);
        List<FacturaDetalle> list = carrito.stream().map(e ->
                new FacturaDetalle(
                        null,
                        save.getId(),
                        new Producto(e.getIdProducto()),
                        e.getCantidad(),
                        new BigDecimal(e.getPrecioUnitario()),
                        new BigDecimal(e.getPrecioVendido()),
                        new BigDecimal(e.getPrecioUnitario()),
                        new BigDecimal(e.getTotal()),
                        new Date(),
                        1,
                        e.getObservacion(),
                        1,
                        cia
                )
        ).toList();

        facturaDetalleRepository.saveAll(list);

        return new ArrayList<>();
    }

    @Override
    public List<VistaFacturasPendientes> findAllByIdcliente(int idcliente) {
        List<VistaFacturasPendientes> vistaFacturasPendientes = new ArrayList<>();
        if (vistaFacturasPendientesRepository.findAllByIdcliente(idcliente).isEmpty())
            return vistaFacturasPendientes;
        else
            return vistaFacturasPendientesRepository.findAllByIdcliente(idcliente);
    }

    @Value("${report.path}")
    private String reportPath;

    @Override
    public String exportReport(String reportFormat, long idFactura, int cia) throws FileNotFoundException, JRException {

        Company company = companyRepository.findById(cia).get();
        Factura factura = facturaRepository.findById(idFactura).get();
        Vendedor vendedor = factura.getIdVendedor();
        Clientes cliente = factura.getCliente();

        List<FacturaDetalleReport> facturaDetalle = facturaDetalleRepository.findByIdFactura(idFactura).stream().map(f ->
                {
                    ValoresFactura valoresFactura = valoresFactura(f.getTotal());
                    ValoresFactura costoUnitario = valoresFactura(f.getPrecioVendido());
                    return new FacturaDetalleReport(
                            cliente.getRtn(),
                            factura.getNumeroFactura(),
                            company.getCompany(),
                            company.getDireccion(),
                            "RIX",
                            "RFX",
                            "CAI",
                            "FI",
                            "FF",
                            company.getRtn(),
                            "X",
                            cliente.getNombre(),
                            "ciudad",
                            "departamento",
                            vendedor.getNombreVendedor(),
                            "condicionpago",
                            cliente.getNumerotelefono(),
                            cliente.getDireccion(),
                            factura.getIsv(),
                            factura.getSubtotal(),
                            factura.getTotal(),
                            "user",
                            "fechai",
                            "obs",
                            BigDecimal.ZERO,
                            factura.getTotal(),
                            f.getId(),
                            f.getProducto().getDescripcion(),
                            costoUnitario.subTotal(),
                            valoresFactura.subTotal(),
                            f.getProducto().getCodigo(),
                            f.getCantidad());
                }
        ).toList();

        File file = ResourceUtils.getFile("classpath:facturaoriginal.jrxml");
        JasperReport jr = JasperCompileManager.compileReport(file.getAbsolutePath());
        JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(facturaDetalle);
        Map<String, Object> p = new HashMap<>();

        byte[] logo = company.getImg();
        p.put("img", new ByteArrayInputStream(logo));

        JasperPrint jasperPrint = JasperFillManager.fillReport(jr, p, ds);
        if (reportFormat.equalsIgnoreCase("html")) {
            JasperExportManager.exportReportToHtmlFile(jasperPrint, reportPath + "factura.html");
        }
        if (reportFormat.equalsIgnoreCase("pdf")) {
            JasperExportManager.exportReportToPdfFile(jasperPrint, reportPath + "factura.pdf");
        }
        return "Patito";
    }

    @Override
    public List<Factura> findAllByIdIn(List<Long> facturasId) {
        return facturaRepository.findAllById(facturasId);
    }

    @Data
    @AllArgsConstructor
    public class FacturaDetalleReport {
        String crtn;
        String numerofactura;
        String company;
        String direccioncia;
        String rango_inicial;
        String rango_final;
        String cai;
        String fecha_inicial;
        String fecha_final;
        String rtncia;
        String fechafactura;
        String nombre;
        String ciudad;
        String departamento;
        String vendedor;
        String condicionpago;
        String numerotelefono;
        String dir;
        BigDecimal isv;
        BigDecimal subtotal;
        BigDecimal total;
        String user;
        String fechaingreso;
        String observacion;
        BigDecimal descuento;
        BigDecimal totalfinal;
        Long idproducto;
        String descripcion;
        BigDecimal preciovendido;
        BigDecimal totalp;
        String codigo;
        Integer cantidad;
    }
}
