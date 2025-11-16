package com.pizzati.clientes.services.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pizzati.clientes.entity.*;
import com.pizzati.clientes.entity.dao.ConsultaProducto;
import com.pizzati.clientes.entity.dao.ProductoResponse;
import com.pizzati.clientes.entity.dao.ReporteCatalogoProducto;
import com.pizzati.clientes.entity.vistas.VistaProductosDisponibles;
import com.pizzati.clientes.repository.*;
import com.pizzati.clientes.services.ProductoService;
import com.pizzati.clientes.utilities.LoggerColor;

import org.springframework.beans.factory.annotation.Value;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import javax.transaction.Transactional;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

@Service
@Transactional

public class ProductoServiceImpl implements ProductoService {
    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));

    ObjectMapper objectMapper = new ObjectMapper();

    private final ProductoRepository productoRepository;
    private final VistaProductosDisponiblesRepository vistaProductosDisponiblesRepository;
    private final VistaProductosRepository vistaProductosRepository;

    private final UbicacionRepository ubicacionRepository;

    private final UnidadRepository unidadRepository;

    private final ProveedorRepository proveedorRepository;
    private final ProductoAppRepository productoAppRepository;

    private final UsuarioRepository usuarioRepository;

    private final CompanyRepository companyRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository, VistaProductosDisponiblesRepository vistaProductosDisponiblesRepository, VistaProductosRepository vistaProductosRepository, UbicacionRepository ubicacionRepository, UnidadRepository unidadRepository, ProveedorRepository proveedorRepository, ProductoAppRepository productoAppRepository, UsuarioRepository usuarioRepository, CompanyRepository companyRepository) {
        this.productoRepository = productoRepository;
        this.vistaProductosDisponiblesRepository = vistaProductosDisponiblesRepository;
        this.vistaProductosRepository = vistaProductosRepository;
        this.ubicacionRepository = ubicacionRepository;
        this.unidadRepository = unidadRepository;
        this.proveedorRepository = proveedorRepository;
        this.productoAppRepository = productoAppRepository;
        this.usuarioRepository = usuarioRepository;
        this.companyRepository = companyRepository;
    }


    @Override
    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public ProductoResponse findById(int id) {
        Producto productoBD = productoRepository.findById(id).orElse(null);
        if (productoBD == null) {
            return null;
        }
//        log.infoRed(productoBD+"");
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        ProductoResponse productoResponse = null;
        try {
            productoResponse = objectMapper.readValue(objectMapper.writeValueAsString(productoBD), ProductoResponse.class);

            Marca idMarca = productoBD.getMarca();
            productoResponse.setNombreMarca(idMarca.getNombreMarca());

            Categoria categoria = productoBD.getCategoria();
            productoResponse.setNombreCategoria(categoria.getNombreCategoria());

            Subcategoria subcategoria = productoBD.getSubcategoria();
            productoResponse.setNombreSubcategoria(subcategoria.getNombreSubCategoria());

        } catch (JsonProcessingException e) {
            log.infoRed("fallo cambio");
            log.infoRed(e.getMessage());
        }
        return productoResponse;
    }

    @Override
    public List<Producto> productosByCia(int cia) {
        List<Producto> productos = productoRepository.findAllByCia(cia);
        return productos;
    }

    @Override
    public List<ProductoResponse> obtenerproductosResponse(int cia) {
        List<Producto> obtener = productoRepository.findAllByCia(cia);
        @SuppressWarnings("LombokBuilder") List<ProductoResponse> pr= obtener.stream().map(act -> ProductoResponse.builder()
                .codigo(act.getCodigo())
                .descripcion(act.getDescripcion())
                .precio1(act.getPrecio1())
                .precio2(act.getPrecio2())
                .precio3(act.getPrecio3())
                .precio4(act.getPrecio4())
                .precio5(act.getPrecio5())
                .existencia(act.getExistencia())
                .reserva(act.getReserva()).build()
        ).toList();

        return pr;
    }


    @Override
    public Producto update(int id, Producto producto) {
        Producto productoBD = productoRepository.findById(id).orElse(null);

        return productoBD;
    }

    @Override
    public Integer reservarProducto(int idproducto, BigDecimal re, int cia) {

        return productoRepository.reservarProducto(idproducto, re, cia);
    }

    @Override
    public List<VistaProductosDisponibles> findAllByCia(int cia) {
        return vistaProductosDisponiblesRepository.findAllByCia(cia);
    }


    @Override
    public Producto getProducto(String codigo, int cia) {
        try{
            return productoRepository.findByCodigoAndCia(codigo, cia).orElse(null);
        }catch (Exception e){
            return null;
        }
    }

    @Override
    public Page<VistaProductosDisponibles> findAllByCia(int cia, Pageable page) {
        return vistaProductosDisponiblesRepository.searchByCiaAndBusqueda(cia,page);
    }

    @Override
    public Page<VistaProductosDisponibles> findAllByCiaBusqueda(Integer cia, String busqueda, Pageable page) {
        String[] busquedaIndividual = busqueda.split(" ");
        for(int i=0;i<busquedaIndividual.length;i++)
        {
            busquedaIndividual[i]=busquedaIndividual[i].trim();
        }

        switch (busquedaIndividual.length){
            case 1:
                return vistaProductosDisponiblesRepository.searchByCiaAndBusqueda(cia,busqueda,page);
            case 2:
                return vistaProductosDisponiblesRepository.searchByCiaAndBusqueda1AndBusqueda2(cia,busquedaIndividual[0],busquedaIndividual[1],page);
            case 3:
                return vistaProductosDisponiblesRepository.searchByCiaAndBusqueda1AndBusqueda2AndBusqueda3(cia,busquedaIndividual[0],busquedaIndividual[1],busquedaIndividual[2],page);
            case 4:
                return vistaProductosDisponiblesRepository.searchByCiaAndBusqueda1AndBusqueda2AndBusqueda3AndBusqueda4(cia,busquedaIndividual[0],busquedaIndividual[1],busquedaIndividual[2],busquedaIndividual[3],page);
            default:
//                return vistaProductosDisponiblesRepository.findAllByCiaAndDescripcionContainingIgnoreCaseOrCiaAndCodigoContainingIgnoreCase(cia,busqueda,cia,busqueda,page);
                return vistaProductosDisponiblesRepository.searchByCiaAndBusqueda(cia,busqueda,page);
        }
    }

    @Override
    public void generarReporte(String format) throws FileNotFoundException, JRException {
        List<ReporteCatalogoProducto> list = productoRepository.findAll().stream().map(s -> new ReporteCatalogoProducto(s.getId(), s.getCodigo(), s.getDescripcion())).toList();
        log.infoGreen("tiene "+list.size());
        String path="C:\\patito\\";

        File file = ResourceUtils.getFile("classpath:reportesencillo.jrxml");

        JasperReport jr= JasperCompileManager.compileReport(file.getAbsolutePath());
        JRBeanCollectionDataSource ds= new JRBeanCollectionDataSource(list);
        Map<String,Object> p=new HashMap<>();
//        byte[] logo =companyRepository.findById(cia).get().getImg();
//        p.put("img", new ByteArrayInputStream(logo));

        JasperPrint jasperPrint= JasperFillManager.fillReport(jr, p, ds);

        if(format.equalsIgnoreCase("html")){
            JasperExportManager.exportReportToHtmlFile(jasperPrint,path+"\\clientes.html");
        }
        if(format.equalsIgnoreCase("pdf")){
            JasperExportManager.exportReportToPdfFile(jasperPrint,path+"\\clientes.pdf");
        }


    }

    @Override
    public Producto getProducto(String codigoProducto) {
        Optional<Producto> obtiene = productoRepository.findById(Integer.valueOf(codigoProducto));
        if(obtiene.isEmpty())
        {
            log.infoRed("Problema con codigo "+codigoProducto);
            return null;
        }
        return obtiene.get();
    }

    @Override
    public ConsultaProducto consultaProducto(int idproducto, int cia, int codUser) {

        Optional<Producto> byId = productoRepository.findById(idproducto);
        if(byId.isEmpty()){
            return null;
        }
        Producto producto = byId.get();
        Categoria categoria = producto.getCategoria();
        Marca marca = producto.getMarca();
        Subcategoria subcategoria = producto.getSubcategoria();
        ConsultaProducto consultaProducto = new ConsultaProducto();

        List<ConsultaProducto.DatosItem> ubicacion = ubicacionRepository.findAllByCia(cia).stream()
                .map(i -> new ConsultaProducto.DatosItem(i.getId() + "", i.getUbicacion()))
                .collect(Collectors.toList());


        List<ConsultaProducto.DatosItem> unidad = unidadRepository.findAllByCia(cia).stream()
                .map(i -> new ConsultaProducto.DatosItem(i.getId() + "", i.getUnidad()))
                .collect(Collectors.toList());

        String []utilidades = new String [5];
        utilidades[0]=producto.getUtilidad1()+"";
        utilidades[1]=producto.getUtilidad2()+"";
        utilidades[2]=producto.getUtilidad3()+"";
        utilidades[3]=producto.getUtilidad4()+"";
        utilidades[4]=producto.getUtilidad5()+"";

        String []precios = new String[5];
        precios[0] = producto.getPrecio1()+"";
        precios[1] = producto.getPrecio2()+"";
        precios[2] = producto.getPrecio3()+"";
        precios[3] = producto.getPrecio4()+"";
        precios[4] = producto.getPrecio5()+"";

        String idproveedorStr = "";
        Optional<Proveedor> hayProveedor = proveedorRepository.findById(producto.getIdproveedor());
        if(hayProveedor.isPresent()){
            idproveedorStr = hayProveedor.get().getProveedor();
        }

        String costoiniciallempiras = producto.getPreciocompra()+"";
        String costoinicialdolar = producto.getPreciocompradolares()+"";
        if(!producto.getArancel().equals("0"))
        {
            double v = producto.getPreciocompra().doubleValue() / (1 + producto.getArancel().doubleValue() / 100.0);
            costoiniciallempiras = new BigDecimal(v+"").setScale(2, RoundingMode.DOWN).toString();
            v = producto.getPreciocompradolares().doubleValue() / (1 + producto.getArancel().doubleValue() / 100.0);
            costoinicialdolar = new BigDecimal(v+"").setScale(2, RoundingMode.DOWN).toString();
        }


        consultaProducto.setDatosProducto(
                new ConsultaProducto.DatosProducto(
                        producto.getCodigo(),
                        producto.getDescripcion(),
                        categoria.getId()+"",
                        categoria.getNombreCategoria(),
                        marca.getId()+"",
                        marca.getNombreMarca(),
                        subcategoria.getId()+"",
                        subcategoria.getNombreSubCategoria(),
                        producto.getIdproveedor()+"",
                        idproveedorStr,
                        producto.getPreciocompra()+"",
                        costoiniciallempiras,
                        producto.getFactor()+"",
                        producto.getPreciocompradolares()+"",
                        costoinicialdolar,
                        producto.getArancel()+"",
                        producto.getUbicacion()+"",
                        producto.getUnidad()+"",
                        utilidades,
                        precios,
                        producto.getObservacion(),
                        producto.getEstado()+""
                )
        );



        consultaProducto.setUbicaciones(ubicacion);
        consultaProducto.setUnidades(unidad);

        Usuario byCodUser = usuarioRepository.findByCodUser(codUser);
        consultaProducto.setUsuario(byCodUser.getUser());

        Company company = companyRepository.findById(cia).get();
        consultaProducto.setSucursal(company.getCompany());


        return consultaProducto;
    }
    @Value("${img.path2}")
    private String imgPath;
    @Override
    public List<byte[]> ObtenerImagenEstablecimiento(int idproducto) throws IOException {
        Producto producto = productoRepository.findById(idproducto).orElse(null);
        String filePath = producto.getFilepathimg();
        if (filePath != null) {
            String[] x = filePath.split(",");

            List<byte[]> re = new ArrayList<>();
            for (String g : x) {
                System.out.println(g);
                byte[] images = Files.readAllBytes(new File(g).toPath());
                re.add(images);
            }

            return re;

        }
        return new ArrayList<>();
    }

    @Override
    public byte[]  ObtenerImagenEstablecimientouna(String filepath) throws IOException {
        return Files.readAllBytes(new File(imgPath+filepath).toPath());
    }




    @Override
    public String SubirImagenEstablecimiento(int id, MultipartFile multipart) throws IOException {
        String[] x = multipart.getContentType().split("/");
        String filePath = imgPath + "producto" + id + "_1." + x[1];
        Producto producto = productoRepository.findById(id).orElse(null);
        if ((producto.getNameimg() == null) || producto.getNameimg().isEmpty()) {

            producto.setNameimg("producto" + id + "_1." + x[1]);
            producto.setTypeimg(multipart.getContentType());
            producto.setFilepathimg(filePath);
            productoRepository.save(producto);

        } else {
            String[] first = producto.getNameimg().split(",");
            System.out.println(first[first.length - 1]);
            String[] second = first[first.length - 1].split("\\.");
            System.out.println(second[0]);
            String[] third = second[0].split("_");
            int valor = Integer.parseInt(third[1]) + 1;
            producto.setNameimg(producto.getNameimg() + "," + "producto" + id + "_" + valor + "." + x[1]);
            filePath = imgPath + "producto" + id + "_" + valor + "." + x[1];
            producto.setTypeimg(producto.getTypeimg() + "," + multipart.getContentType());
            producto.setFilepathimg(producto.getFilepathimg() + "," + filePath);
        }
        try {
            multipart.transferTo(new File(filePath));
        } catch (IOException e) {
            System.err.println(e);
        }

        if (multipart != null) {
            return filePath;
        }
        return null;
    }

    public String modificarimagenestablecimiento(int id, String name, MultipartFile multipart) throws IOException {
        String[] x = multipart.getContentType().split("/");
        Producto producto = productoRepository.findById(id).orElse(null);
        int ubicacion = -1;
        String[] first = producto.getNameimg().split(",");
        for (int i = 0; i < first.length; i++) {
            if (first[i].equals(name))
                ubicacion = i;
        }
        first[ubicacion] = name.split("\\.")[0] + "." + x[1];
        String nameimg = List.of(first).stream().collect(Collectors.joining(","));
        String[] second = producto.getTypeimg().split(",");
        second[ubicacion] = multipart.getContentType();
        String typeimg = List.of(second).stream().collect(Collectors.joining(","));
        String[] third = producto.getFilepathimg().split(",");
        third[ubicacion] = imgPath + name.split("\\.")[0] + "." + x[1];
        String ruta = List.of(third).stream().collect(Collectors.joining(","));
        producto.setNameimg(nameimg);
        producto.setTypeimg(typeimg);
        producto.setFilepathimg(ruta);
        productoRepository.save(producto);
        try {
            String filep = imgPath + name;
            File fileToDelete = new File(filep);
            if (fileToDelete.exists()) {
                if (fileToDelete.delete()) {
                    System.out.println("El archivo fue eliminado con éxito.");
                } else {
                    System.err.println("Error: No se pudo eliminar el archivo.");
                }
            } else {
                System.err.println("Error: El archivo no existe.");
            }
            multipart.transferTo(new File(imgPath + name.split("\\.")[0] + "." + x[1]));
        } catch (IOException e) {
            System.err.println(e);
        }
        if (multipart != null) {
            return imgPath + name.split("\\.")[0] + "." + x[1];
        }
        return null;
    }

    public String eliminarimagenestablecimiento(int id, String name) throws IOException {
        Producto producto = productoRepository.findById(id).orElse(null);
        int ubicacion = -1;
        String[] first = producto.getNameimg().split(",");
        for (int i = 0; i < first.length; i++) {
            if (first[i].equals(name))
                ubicacion = i;
        }
        first[ubicacion] = "";
        String nameimg = List.of(first).stream().filter(c -> !c.isEmpty()).collect(Collectors.joining(","));
        String[] second = producto.getTypeimg().split(",");
        second[ubicacion] = "";
        String typeimg = List.of(second).stream().filter(c -> !c.isEmpty()).collect(Collectors.joining(","));
        String[] third = producto.getFilepathimg().split(",");
        third[ubicacion] = "";
        String ruta = List.of(third).stream().filter(c -> !c.isEmpty()).collect(Collectors.joining(","));
        producto.setNameimg(nameimg);
        producto.setTypeimg(typeimg);
        producto.setFilepathimg(ruta);
        productoRepository.save(producto);
        String filep = imgPath + name;
        File fileToDelete = new File(filep);
        if (fileToDelete.exists()) {
            if (fileToDelete.delete()) {
                System.out.println("El archivo fue eliminado con éxito.");
            } else {
                System.err.println("Error: No se pudo eliminar el archivo.");
            }
        } else {
            System.err.println("Error: El archivo no existe.");
        }

        return null;
    }

    @Override
    public ProductoApp saveProducto(ProductoApp producto) {
        producto.setFechacreacion(""+ LocalDateTime.now());
        producto.setPrecioinicial(null);
        producto.setCostoenletras(productoAppRepository.obtenerCostoEnLetras(producto.getPreciocompra().doubleValue()));
        return productoAppRepository.save(producto);
    }

    @Override
    public Page<Producto> findAllProductsByCia(int cia, Pageable page) {
        return productoRepository.findAllByCia(cia,page);
    }

    @Override
    public Page<Producto> findAllProductsByCiaAndBusqueda(int cia, String busqueda, Pageable page) {
        String[] busquedaIndividual = busqueda.split(" ");
        for(int i=0;i<busquedaIndividual.length;i++)
        {
            busquedaIndividual[i]=busquedaIndividual[i].trim();
        }
        switch (busquedaIndividual.length){
            case 1:
                return productoRepository.searchByCiaAndBusqueda(cia,busqueda,page);
            case 2:
                return productoRepository.searchByCiaAndBusqueda1AndBusqueda2(cia,busquedaIndividual[0],busquedaIndividual[1],page);
            case 3:
                return productoRepository.searchByCiaAndBusqueda1AndBusqueda2AndBusqueda3(cia,busquedaIndividual[0],busquedaIndividual[1],busquedaIndividual[2],page);
            case 4:
                return productoRepository.searchByCiaAndBusqueda1AndBusqueda2AndBusqueda3AndBusqueda4(cia,busquedaIndividual[0],busquedaIndividual[1],busquedaIndividual[2],busquedaIndividual[3],page);
            default:
                return productoRepository.searchByCiaAndBusqueda(cia,busqueda,page);
        }
    }

}
