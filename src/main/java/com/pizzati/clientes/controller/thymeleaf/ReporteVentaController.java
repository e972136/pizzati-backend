package com.pizzati.clientes.controller.thymeleaf;

import com.pizzati.clientes.entity.Company;
import com.pizzati.clientes.entity.vistas.VistaReporteVenta;
import com.pizzati.clientes.repository.VistaReporteVentaRepository;
import com.pizzati.clientes.services.CompanyService;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/reporte-venta")
public class ReporteVentaController {

    private final VistaReporteVentaRepository vistaReporteVentaRepository;
    private final CompanyService companyService;

    public ReporteVentaController(VistaReporteVentaRepository vistaReporteVentaRepository, CompanyService companyService) {
        this.vistaReporteVentaRepository = vistaReporteVentaRepository;
        this.companyService = companyService;
    }


    @GetMapping()
    public ModelAndView inicio(
            @RequestParam(defaultValue = "0") int cia
    )
    {

        ModelAndView mav = new ModelAndView("./reporte/reporte-principal");

        List<VistaReporteVenta> list = vistaReporteVentaRepository.findAll();

        if (cia != 0){
            list = list.stream().filter(e->e.getCia()==cia).toList();
        }

        Integer max = list.stream().map(v -> v.getUnidadesVendidas()).max(Integer::compareTo).orElse(1);
        mav.addObject("list",list);
        mav.addObject("max",max);

        List<Ejemplo> dibujos = generarSvg(list, max);
        mav.addObject("dibujos",dibujos);

        List<Company> all = companyService.findAll();
        mav.addObject("companies", all);

        return mav;
    }

    private List<Ejemplo> generarSvg(List<VistaReporteVenta> list, Integer max) {

        List<Ejemplo> dibujos = new ArrayList<>();

        list.forEach(v->{
            int valido = (v.getUnidadesVendidas() * 1000) / max;
//            System.out.println(valido+" "+v.getUnidadesVendidas()+" "+v.getDescripcion()+" "+v.getIdProducto());
            StringBuilder svg = new StringBuilder();
            svg.append("<?xml version='1.0' encoding='UTF-8' standalone='no' ?>");
            svg.append("<svg xmlns='http://www.w3.org/2000/svg' xml:space='preserve' height='100' width='1000' xmlns:xlink='http://www.w3.org/1999/xlink'>");
            svg.append("<rect width='"+valido+"' height='50' x='0' y='0' stroke-width='2' stroke='green' fill='#033dfc'/>");
            svg.append("<text text-anchor='start' x='5' y='35' fill='red'  font-size='30' font-weight='bold'>" + v.getDescripcion() + "</text>");
            svg.append("</svg>");

            dibujos.add(new Ejemplo(v.getIdProducto(),svg.toString(),v.getUnidadesVendidas()));

//            String path = "c:\\patito\\"+v.getIdProducto()+".svg";
//            try{
//                File f = new File(path);
//                FileWriter fw = new FileWriter(f,false);
//                BufferedWriter bw = new BufferedWriter(fw);
//                bw.write(svg.toString());
//                bw.close();
//                fw.close();
//            }catch (Exception e){
//
//            }
        });

        return dibujos;
    }


    @AllArgsConstructor
    @Data
    class Ejemplo{
        int id;
        String svg;
        int cantidad;
    }
}
