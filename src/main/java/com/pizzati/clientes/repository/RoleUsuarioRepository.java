package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.RoleUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface RoleUsuarioRepository extends JpaRepository<RoleUsuario, Integer> {

    @Query(value="select count(*) " +
            "FROM RoleUsuario as ru, Role as r, Usuario as u, RolePermiso as rp, Permisos as p " +
            "where p.id=:perm and ru.cia=:cia and u.codUser=:idUsuario " +
            "and r.id=ru.roleid " +
            "and u.codUser = ru.usuarioid " +
            "and rp.roleid=r.id " +
            "and p.id=rp.permisoid")
    Integer tienePermiso(int idUsuario, int cia, int perm);


}
