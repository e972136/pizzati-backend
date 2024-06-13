package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.BitacoraVisitas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BitacoraVisitasRepository extends JpaRepository<BitacoraVisitas,Integer> {
        BitacoraVisitas findFirstByIdgiraAndCiaAndEstadoAndFechafinIsNullOrderByFechainicioDesc(int idgira, int cia, int estado);
}
