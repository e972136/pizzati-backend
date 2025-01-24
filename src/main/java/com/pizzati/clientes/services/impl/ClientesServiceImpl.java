package com.pizzati.clientes.services.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pizzati.clientes.controller.thymeleaf.PedidoSucursalThymeleafController;
import com.pizzati.clientes.entity.Clientes;
import com.pizzati.clientes.entity.dao.*;
import com.pizzati.clientes.entity.vistas.VistaClientesDisponible;
import com.pizzati.clientes.entity.vistas.VistaClientesInfo;
import com.pizzati.clientes.entity.vistas.VistaClientesSaldo;
import com.pizzati.clientes.repository.*;
import com.pizzati.clientes.services.ClientesService;
import com.pizzati.clientes.utilities.ClienteRetrofit;
import com.pizzati.clientes.utilities.LoggerColor;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static java.util.Objects.isNull;

@Service
public class ClientesServiceImpl implements ClientesService {

    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));

    private final ClientesRepository clientesRepository;
    private final VistaClientesSaldoRepository vistaClientesSaldoRepository;
    private final VistaClientesInfoRepository vistaClientesInfoRepository;

    private final ExtraRepository extraRepository;
    private final DescuentoRepository descuentoRepository;
    private final VistaClientesDisponibleRepository vistaClientesDisponibleRepository;


    private final GiraRepository giraRepository;

    public ClientesServiceImpl(ClientesRepository clientesRepository, VistaClientesSaldoRepository vistaClientesSaldoRepository, VistaClientesInfoRepository vistaClientesInfoRepository, ExtraRepository extraRepository, DescuentoRepository descuentoRepository, VistaClientesDisponibleRepository vistaClientesDisponibleRepository, GiraRepository giraRepository, ObjectMapper objectMapper, TablasRepository tablasRepository) {
        this.clientesRepository = clientesRepository;
        this.vistaClientesSaldoRepository = vistaClientesSaldoRepository;
        this.vistaClientesInfoRepository = vistaClientesInfoRepository;
        this.extraRepository = extraRepository;
        this.descuentoRepository = descuentoRepository;
        this.vistaClientesDisponibleRepository = vistaClientesDisponibleRepository;
        this.giraRepository = giraRepository;
        this.objectMapper = objectMapper;

        this.tablasRepository = tablasRepository;
    }

    private final ObjectMapper objectMapper;


    @Value("${img.path}")
    private String imgPath;

    @Override
    public List<ClientesResponse> findAllByCia(int cia) {
        List<Clientes> abc = clientesRepository.findAllByCiaOrderByNombre(cia);
        return abc
                .stream()
                .filter(c -> !c.getNombre().isEmpty())
                .map(ClientesResponse::fromEntity)
                .toList();
    }

    @Override
    public List<VistaClientesSaldo> findAllByCiaOrderByNombre(int cia) {
        return vistaClientesSaldoRepository.findAllByCiaOrderByNombre(cia);

    }

    @Override
    public Optional<VistaClientesSaldo> obtenerclienteporid(Long id) {
        return vistaClientesSaldoRepository.findById(id);
    }

    @Override
    public Optional<ClientesResponse> findById(Long id) {
        Optional<Clientes> c = clientesRepository.findById(id);

        if (c.isPresent()) {
            return c.stream().map(ClientesResponse::fromEntity).findFirst();
        } else {
            return Optional.empty();
        }
    }

    @Override
    public ClienteRetrofit saveCliente(ClientesReq r) {
        Clientes c = new Clientes();
        c.setId(null);
        c.setNombre(r.getNombre().toUpperCase());
        c.setRtn(r.getRtn().toUpperCase());
        c.setIdentidad(r.getIdentidad().toUpperCase());
        c.setUsuarioingreso(Integer.parseInt("" + r.getUsuarioingreso()));
        c.setCia(Integer.parseInt("" + r.getCia()));
        c.setCiudad(6);
        c.setDepartamento(1);
        c.setDescuento(clientesRepository.findAllByCiaOrderByNombre(c.getCia()).get(0).getDescuento());
        c.setDiaslimite(0);
        c.setDireccion(r.getDireccion().toUpperCase());
        c.setEncargado(r.getEncargado().toUpperCase());
        c.setPropietario(r.getPropietario().toUpperCase());
        c.setEstado(0);
        c.setExtra(clientesRepository.findAllByCiaOrderByNombre(c.getCia()).get(0).getExtra());
        c.setFechacreacion(new Date());
        c.setFechaultimacompra(null);
        c.setGira(clientesRepository.findAllByCiaOrderByNombre(c.getCia()).get(0).getGira());
        c.setNumerotelefono(r.getTelefono().toUpperCase());
        c.setObservacion(r.getObservacion().toUpperCase());
        c.setLimite(new BigDecimal(0));
        c.setSaldo(new BigDecimal(0));
        if (clientesRepository.findFirstByRtnAndCia(c.getRtn(), c.getCia()) != null) {
            return new ClienteRetrofit(0, "Ya existe un cliente con ese RTN, por ende el cliente ya ha sido ingresado previamente.");
        }
        if (clientesRepository.findFirstByIdentidadAndCia(c.getIdentidad(), c.getCia()) != null) {
            return new ClienteRetrofit(0, "Ya existe un cliente con esa identidad, por ende el cliente ya ha sido ingresado previamente.");
        }
        return new ClienteRetrofit(clientesRepository.save(c).getId().intValue(), "Cliente ingresado exitosamente");

    }

    @Override
    public Optional<Clientes> findClienteById(Long id) {
        return clientesRepository.findById(id);
    }


    @Override
    public String SubirImagenEstablecimiento(Long id, MultipartFile multipart) throws IOException {
        String[] x = multipart.getContentType().split("/");
        String filePath = imgPath + "cliente_" + id + "." + x[1];
        Clientes cliente = clientesRepository.findById(id).orElse(null);
        cliente.setNameimg("cliente_" + id + "." + x[1]);
        cliente.setTypeimg(multipart.getContentType());
        cliente.setFilepathimg(filePath);
        clientesRepository.save(cliente);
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

    @Override
    public byte[] ObtenerImagenEstablecimiento(Long idcliente) throws IOException {
        Clientes clientes = clientesRepository.findById(idcliente).orElse(null);
        String filePath = clientes.getFilepathimg();
        System.out.println(filePath);
        byte[] images = Files.readAllBytes(new File(filePath).toPath());
        return images;
    }


    @Override
    public Page<ClientesResponse> findAllByCia(int cia, Pageable page) {
        Page<Clientes> allByCia = clientesRepository.findAllByCia(cia, page);
        Page<ClientesResponse> map = allByCia.map(act -> ClientesResponse.builder()
                .cia(act.getCia())
                .identidad(act.getIdentidad())
                .saldo(act.getSaldo())
                .limite(act.getLimite())
                .nombre(act.getNombre())
                .rtn(act.getRtn())
                .id(act.getId())
                .estado(act.getEstado())
                .usuarioingreso(99).build()
        );
        return map;
    }

//    @Override
//    public Page<ClientesResponse> findAllByCia(Integer cia, String busqueda, Pageable page) {
//        Page<Clientes> allByCia = clientesRepository.findAllByCiaAndIdentidadContainingAndLimiteGreaterThanOrCiaAndNombreContainingAndLimiteGreaterThan(cia,busqueda, BigDecimal.ONE,cia,busqueda, BigDecimal.ONE,page);
//        Page<ClientesResponse> map = allByCia.map(act -> ClientesResponse.builder()
//                .cia(act.getCia())
//                .identidad(act.getIdentidad())
//                .saldo(act.getSaldo())
//                .limite(act.getLimite())
//                .nombre(act.getNombre())
//                .rtn(act.getRtn())
//                .id(act.getId())
//                .usuarioingreso(99).build()
//        );
//        return map;
//    }

    @Override
    public Page<ClientesResponse> findClientesCreditoByCia(Integer cia, Pageable page) {
        Page<Clientes> allByCia = clientesRepository.findAllByCiaAndLimiteGreaterThan(cia, BigDecimal.ONE, page);
        Page<ClientesResponse> map = allByCia.map(act -> ClientesResponse.builder()
                .cia(act.getCia())
                .identidad(act.getIdentidad())
                .saldo(act.getSaldo())
                .limite(act.getLimite())
                .nombre(act.getNombre())
                .rtn(act.getRtn())
                .id(act.getId())
                .estado((act.getEstado()))
                .usuarioingreso(99).build()
        );
        return map;
    }

    @Override
    public Page<ClientesResponse> findClientesCreditoByCiaAndBusqueda(Integer cia, String busqueda, Pageable page) {
        Page<Clientes> allByCia = clientesRepository.findAllByCiaAndIdentidadContainingAndLimiteGreaterThanOrCiaAndNombreContainingAndLimiteGreaterThan(cia, busqueda, BigDecimal.ONE, cia, busqueda, BigDecimal.ONE, page);
        Page<ClientesResponse> map = allByCia.map(act -> ClientesResponse.builder()
                .cia(act.getCia())
                .identidad(act.getIdentidad())
                .saldo(act.getSaldo())
                .limite(act.getLimite())
                .nombre(act.getNombre())
                .rtn(act.getRtn())
                .id(act.getId())
                .estado(act.getEstado())
                .usuarioingreso(99).build()
        );
        return map;
    }

    @Override
    public Page<ClientesListado> obtenerListadoClientes(String busqueda, int cia, Pageable page) {
        Page<Clientes> allByCia;
        if (isNull(busqueda) || busqueda.isEmpty()) {
            allByCia = clientesRepository.findAllByCia(cia, page);
        } else {
            allByCia = clientesRepository.findAllByCiaAndNombreContaining(cia, busqueda, page);
        }

        Map<Long, VistaClientesInfo> collect = vistaClientesInfoRepository.findAll().stream().collect(Collectors.toMap(VistaClientesInfo::getId, t -> t));

        return allByCia.map(act -> {
                    VistaClientesInfo vistaClientesInfo = collect.get(act.getId());
                    return new ClientesListado(
                            act.getId() + "",
                            act.getNombre(),
                            act.getRtn(),
                            act.getCia() + "",
                            vistaClientesInfo.getCiudad_nombre(),
                            vistaClientesInfo.getDepartamento_nombre(),
                            vistaClientesInfo.getGira(),
                            vistaClientesInfo.getVendedor()
                    );
                }
        );
    }

    @Override
    public List<String> obtenerGirasPorCia(int cia) {
        return vistaClientesInfoRepository.obtenerGirasAsignadas(cia);
    }

    @Override
    public Page<ClientesListado> obtenerListadoClientesPorGira(String busqueda, int cia, String gira, Pageable page) {

        Page<VistaClientesInfo> allByCiaAndGira;

        if (isNull(busqueda) || busqueda.isEmpty()) {
            allByCiaAndGira = vistaClientesInfoRepository.findAllByCiaAndGira(cia, gira, page);
        } else {
            allByCiaAndGira = vistaClientesInfoRepository.findAllByCiaAndGiraAndNombreContaining(cia, gira, busqueda, page);
        }


        return allByCiaAndGira.map(act -> new ClientesListado(
                act.getId() + "",
                act.getNombre(),
                act.getRtn(),
                act.getCia() + "",
                act.getCiudad_nombre(),
                act.getDepartamento_nombre(),
                act.getGira(),
                act.getVendedor()
        ));

    }

    private final TablasRepository tablasRepository;

    @Override
    public List<TablaNichoCliente> traerNichosCliente(Long id) {
        Double numeroDecimal;
        List<TablasDAO> nichos = tablasRepository.findAllByGrupo("nicho");
        Clientes byId = clientesRepository.findById(id).get();
        List<TablaNichoCliente> x = new ArrayList<>();

        if (isNull(byId.getNicho()) || byId.getNicho().isEmpty()) {
            for (TablasDAO nicho : nichos) {
                x.add(new TablaNichoCliente(nicho.idgrupo(), nicho.descripcion(), false));
            }
            return x;
        }

        Map<String, String> collect = Arrays.stream(byId.getNicho().split(",")).collect(Collectors.toMap(Object::toString, Function.identity()));

        for (TablasDAO nicho : nichos) {
            x.add(new TablaNichoCliente(nicho.idgrupo(), nicho.descripcion(), collect.containsKey(nicho.idgrupo())));
        }
        return x;
    }

    @Override
    public ConsultaCliente obtenerInfoClientesModifica(Long idcliente, int cia) {

        Optional<Clientes> byId = clientesRepository.findById(idcliente);
        if (byId.isEmpty()) {
            return null;
        }

        Clientes clientes = byId.get();
        ConsultaCliente x = new ConsultaCliente();
        byte[] bytes = null;
        try {
            bytes = ObtenerImagenEstablecimiento(idcliente);
        } catch (Exception e) {
            System.out.println("Sin imagen");
        }

        VistaClientesInfo infoDeptoCiudad = vistaClientesInfoRepository.findById(idcliente).get();

        x.setDatosCliente(new ConsultaCliente.DatosCliente(
                clientes.getIdentidad(),
                clientes.getRtn(),
                clientes.getNombre(),
                clientes.getNumerotelefono(),
                clientes.getPropietario(),
                clientes.getEncargado(),
                clientes.getDireccion(),
                clientes.getDepartamento() + "",
                infoDeptoCiudad.getDepartamento_nombre(),
                clientes.getCiudad() + "",
                infoDeptoCiudad.getCiudad_nombre(),
                clientes.getLimite() + "",
                clientes.getDiaslimite() + "",
                clientes.getEstado() + "",
                clientes.getObservacion(),
                clientes.getExtra(),
                clientes.getDescuento(),
                clientes.getGira() + "",
                clientes.getNicho(),
                bytes
        ));

        List<ConsultaCliente.DatosItem> collect = extraRepository.findAll().stream()
                .filter(e -> e.getCia() == cia)
                .map(i -> new ConsultaCliente.DatosItem(i.getId() + "", i.getExtra()))
                .collect(Collectors.toList());


        List<ConsultaCliente.DatosItem> descuento = descuentoRepository.findAll().stream()
                .filter(e -> e.getCia() == cia)
                .map(i -> new ConsultaCliente.DatosItem(i.getId() + "", i.getDescuento()))
                .collect(Collectors.toList());

        List<ConsultaCliente.DatosItem> giras = giraRepository.findAll().stream()
                .filter(e -> e.getCia() == cia)
                .map(i -> new ConsultaCliente.DatosItem(i.getId() + "", i.getGira()))
                .collect(Collectors.toList());

        List<ConsultaCliente.DatosItem> nichos = tablasRepository.findAllByGrupo("nicho").stream()
                .map(i -> new ConsultaCliente.DatosItem(i.idgrupo() + "", i.descripcion()))
                .collect(Collectors.toList());

        x.setExtra(collect);
        x.setDescuento(descuento);
        x.setGiras(giras);
        x.setNichos(nichos);

        return x;
    }

    @Override
    public Page<ClientesResponse> findAllByCiaAndRtnContainingOrCiaAndNombreContaining(Integer cia, String busqueda, Pageable page) {
        Page<Clientes> allByCia = clientesRepository.findAllByCiaAndRtnContainingOrCiaAndNombreContaining(cia, busqueda, cia, busqueda, page);
        Page<ClientesResponse> map = allByCia.map(act -> ClientesResponse.builder()
                .cia(act.getCia())
                .identidad(act.getIdentidad())
                .saldo(act.getSaldo())
                .limite(act.getLimite())
                .nombre(act.getNombre())
                .rtn(act.getRtn())
                .id(act.getId())
                .estado(act.getEstado())
                .usuarioingreso(99).build()
        );
        return map;
    }

    @Override
    public ClientesResponse saveClienteRtn(PedidoSucursalThymeleafController.DetalleCliente detalleCliente, Integer cia) {
        Clientes clientes = null;
        try {
            clientes = clientesRepository.findByRtnAndNombreAndCia(detalleCliente.getRtnCliente(), detalleCliente.getNombreCliente(), cia);
        } catch (Exception e) {
            log.infoRed(e.getMessage());
            return ClientesResponse.builder().rtn(detalleCliente.getRtnCliente()).build();
        }


        log.infoRed("cliente: " + clientes);
        if (clientes != null) {
            return ClientesResponse.fromEntity(clientes);
        }
        clientes = Clientes.builder()
                .cia(cia)
                .rtn(detalleCliente.getRtnCliente())
                .ciudad(9)
                .departamento(1)
                .usuarioingreso(8383)
                .nombre(detalleCliente.getNombreCliente())
                .estado(1)
                .limite(BigDecimal.TEN)
                .saldo(BigDecimal.ZERO)
                .build();
        Clientes save = clientesRepository.save(clientes);
        return ClientesResponse.fromEntity(save);
    }

    @Override
    public boolean updateClientesWeb(Long id, ClientesWebDao clientesResponseWeb, Integer idUsuario) {
        Clientes x=clientesRepository.findById(id).get();

        x.setNombre(clientesResponseWeb.getNombre());
        x.setRtn(clientesResponseWeb.getRtn());
        x.setDireccion(clientesResponseWeb.getDireccion());
        x.setGira(clientesResponseWeb.getGira());
        x.setDepartamento(clientesResponseWeb.getDepartamento());
        x.setCiudad(clientesResponseWeb.getCiudad());
        x.setLimite(clientesResponseWeb.getLimite());
        x.setUsuariomodifica(idUsuario);

        try {
            x = clientesRepository.save(x);
        }catch (Exception e){
            log.infoRed(e.getMessage());
            return false;
        }

        return true;
    }

    @Override
    public List<Clientes> findAllByIdIn(Set<Long> clientesPedido) {
        return clientesRepository.findAllByIdIn(clientesPedido);
    }

    @Override
    public Clientes findFirstByNombreAndCia(String consumidorFinal, Integer cia) {
        return clientesRepository.findFirstByNombreAndCia(consumidorFinal,cia);
    }

    @Override
    public VistaClientesDisponible findById(int id) {
        return vistaClientesDisponibleRepository.findById(id);
    }


//    @Data
//    @AllArgsConstructor
//    @NoArgsConstructor
//    public class ClientesInfo{
//            int idclinente;
//            int ciudadId;
//            String ciudadNombre;
//            int departamentoId;
//            String departamentoNombre;
//            int giraId;
//            String giraNombre;
//            String vendedor;
//    }

//    @Override
//    public ClientesResponse findById(Long id) {
//        Clientes x=clientesRepository.findById(id).get();
//        ClientesResponse cliente = ClientesResponse
//                .builder()
//                .cia(x.getCia())
//                .nombre(x.getNombre())
//                .rtn(x.getRtn())
//                .id(x.getId())
//                .usuarioingreso(99).build();
//        return cliente;
//    }
//
//    @Override
//    public ClientesResponse updateClientes(Long id, ClientesRequest clientesRequest) {
//        Clientes x=clientesRepository.findById(id).get();
//        System.err.println("1\n"+x);
//        if(x==null)
//            return null;
//        x.setNombre(clientesRequest.getNombre());
//        x.setRtn(clientesRequest.getRtn());
//        x.setUsuarioingreso(99);
//        System.err.println("2\n"+x);
//        x = clientesRepository.save(x);
//        ClientesResponse clientesResponse=null;
//
//        try {
//            clientesResponse = objectMapper.readValue(objectMapper.writeValueAsString(x),ClientesResponse.class);
//        } catch (JsonProcessingException e) {
//            throw new RuntimeException(e);
//        };
//        return clientesResponse;
//
//    }
//    @Override
//    public ClientesResponse saveClientes(ClientesRequest clientesRequest) {
////        Clientes x=Clientes.of(null,clientesRequest.getNombre(),clientesRequest.getRtn(),clientesRequest.getCia(),99);
//       // x=clientesRepository.save(x);
////        ClientesResponse cliente=ClientesResponse
////                .builder()
////                .cia(x.getCia())
////                .rtn(x.getRtn())
////                .nombre(x.getNombre())
////                .usuarioingreso(99).build();
//        Clientes x=null;
//        try {
//            x=objectMapper.readValue(objectMapper.writeValueAsString(clientesRequest),Clientes.class);
//        } catch (JsonProcessingException e) {
//            throw new RuntimeException(e);
//        }
//        //x.setId(65892L);
//        System.out.println(x);
//        x.setUsuarioingreso(99);
//        clientesRepository.save(x);
//        return null;
//    }
//    @Override
//    public void deleteClientes(Long id) {
//        Clientes x=clientesRepository.findById(id).get();
//        if(x==null){
//            System.out.println("Cliente no encontrado");
//            return;
//        }
//        clientesRepository.delete(x);
//    }


}
