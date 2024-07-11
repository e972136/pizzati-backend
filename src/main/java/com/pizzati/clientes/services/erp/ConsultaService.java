package com.pizzati.clientes.services.erp;

import com.pizzati.clientes.repository.PedidoRepository;
import com.pizzati.clientes.services.CompanyService;
import com.pizzati.clientes.services.PedidoService;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ConsultaService {
    private final JdbcTemplate jdbcTemplate;
    private final CompanyService companyService;
    private final PedidoRepository pedidoRepository;

    public ConsultaService(JdbcTemplate jdbcTemplate, CompanyService companyService, PedidoRepository pedidoRepository) {
        this.jdbcTemplate = jdbcTemplate;
        this.companyService = companyService;
        this.pedidoRepository = pedidoRepository;
    }
    public void ejecutarConsulta(String consulta) {
        try {
            jdbcTemplate.execute(consulta);
            // Si necesitas manejar algún resultado o lógica adicional aquí, puedes hacerlo.
        } catch (Exception e) {
            // Manejo de excepciones
            e.printStackTrace();
            throw new RuntimeException("Error al ejecutar la consulta: " + consulta, e);
        }
    }
    public List<Map<String, Object>> llenarTabla(String consulta) {
        try {
            List<Map<String, Object>> resultado = jdbcTemplate.queryForList(""+consulta);
            return resultado;
        } catch (Exception e) {
            // Manejo de excepciones
            e.printStackTrace();
            throw new RuntimeException("Error al ejecutar la consulta: " + consulta, e);
        }
    }


    public List<String> llenarArreglo(String consulta){
        try {
            List<String> resultado = jdbcTemplate.queryForList(consulta,String.class);
            System.err.println(resultado);
            return resultado;
        } catch (Exception e) {
            // Manejo de excepciones
            e.printStackTrace();
            throw new RuntimeException("Error al ejecutar la consulta: " + consulta, e);
        }
    }

    public boolean versiesta(String sql) {
        try {
            // Ejecutar la consulta y verificar si hay resultados
            List<Object[]> rows = jdbcTemplate.query(sql, (rs, rowNum) -> {
                // No es necesario procesar cada fila, solo necesitamos saber si hay resultados
                return new Object[]{};
            });

            return !rows.isEmpty(); // Si hay filas, devuelve true; de lo contrario, devuelve false
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public String valor(String sql) {
        return jdbcTemplate.queryForObject(sql, String.class);
    }

    public byte[] sacarimagen(int cia){
        return companyService.findById(cia).getImg();
    }

    public byte[] sacarimagenfirma(int id){
        return pedidoRepository.findById(id).get().getFirma();
    }
    public String doble(String XX, String XY){
        jdbcTemplate.execute(XX);
        return jdbcTemplate.queryForObject(XY, new Object[]{}, String.class);
    }


}
