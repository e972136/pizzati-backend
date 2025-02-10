package com.pizzati.clientes.services.impl;

import com.pizzati.clientes.entity.Company;
import com.pizzati.clientes.entity.Usuario;
import com.pizzati.clientes.entity.dao.CompanyResponse;
import com.pizzati.clientes.repository.CompanyRepository;
import com.pizzati.clientes.repository.RoleUsuarioRepository;
import com.pizzati.clientes.repository.UsuarioRepository;
import com.pizzati.clientes.services.UsuarioService;
import com.pizzati.clientes.utilities.LoggerColor;
import com.pizzati.clientes.utilities.Validacion;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class UsuarioServiceImpl implements UsuarioService, Validacion {
    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));
    private final UsuarioRepository usuarioRepository;
    private final CompanyRepository companyRepository;

    private final RoleUsuarioRepository roleUsuarioRepository;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository, CompanyRepository companyRepositorio, CompanyRepository companyRepository, RoleUsuarioRepository roleUsuarioRepository) {
        this.usuarioRepository = usuarioRepository;

        this.companyRepository = companyRepository;
        this.roleUsuarioRepository = roleUsuarioRepository;
    }

    @Override
    public List<Usuario> getUsuarios() {
        return usuarioRepository.findAll();
    }


    @Override
    public List<CompanyResponse> getCompanies() {
        List<Company> all = companyRepository.findAllByOrderById();
        List<CompanyResponse> collect = all.stream().map(company -> CompanyResponse.of(company.getId(), company.getCompany())).toList();
        return collect;

    }



    @Override
    public int validacion_usuario(String usuario, String password,int cia) {
        password=hashPassword(password);
        return usuarioRepository.comprobacion(usuario,password,cia);

    }

    @Override
    public int getIdUser(String user) {
        Usuario usuario = usuarioRepository.findByUser(user);
        return usuario.getCodUser();
    }

    @Override
    public int getIdUserByCia(String user, int cia) {
        Usuario usuario = usuarioRepository.findByUserAndCia(user,cia);
        return usuario.getCodUser();
    }

    @Override
    public Usuario getIdVendedor(int id) {
        return usuarioRepository.findByCodUser(id);
    }

    @Override
    public int comprobacionUsuario(String usuario, String clave, int cia) {
        clave=hashPassword(clave);
        return usuarioRepository.comprobacion_usuario(usuario,clave, cia);
    }

    @Override
    @Transactional
    public List<Usuario> comprobacionUsuarioTabla(String usuario, String clave) {
        clave=hashPassword(clave);
        return usuarioRepository.comprobacion_usuario_tabla(usuario,clave);
    }

    @Override
    public boolean tienePermiso(int idUsuario, int cia, int perm) {

        Integer i = roleUsuarioRepository.tienePermiso(idUsuario, cia, perm);
        if(i.equals(0)){
            log.infoRed("Intento de acceso de idusuario:"+idUsuario+" cia:"+cia +" perm:"+perm+" acceso:"+(!i.equals(0)));
        }
        return !i.equals(0);
    }


}
