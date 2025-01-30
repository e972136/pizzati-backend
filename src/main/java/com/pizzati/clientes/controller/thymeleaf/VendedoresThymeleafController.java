package com.pizzati.clientes.controller.thymeleaf;

import com.pizzati.clientes.entity.Company;
import com.pizzati.clientes.entity.dao.VendedorVentasDto;
import com.pizzati.clientes.services.CompanyService;
import com.pizzati.clientes.services.VendedorService;
import com.pizzati.clientes.utilities.LoggerColor;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static com.pizzati.clientes.utilities.MetodosGenerales.cambioFormatoAEstandar;
import static java.util.Objects.isNull;

@Controller
@RequestMapping("/vendedor")
public class VendedoresThymeleafController {
    private final LoggerColor log = new LoggerColor(LoggerFactory.getLogger(getClass()));
    private final CompanyService companyService;
    private final VendedorService vendedorService;

    public VendedoresThymeleafController(CompanyService companyService, VendedorService vendedorService) {
        this.companyService = companyService;
        this.vendedorService = vendedorService;
    }

    @GetMapping()
    public ModelAndView inicio(
    )
    {
        log.info("inicio");
        ModelAndView mav = new ModelAndView("./vendedor/principal");
        List<Company> all = companyService.findAll();
        mav.addObject("companies", all);
        return mav;
    }
    @GetMapping("/cia")
    public ModelAndView getAllVendedores(
//            @RequestParam int cia,
            @RequestParam(required = false) String fechaDesde,
            HttpServletRequest request
    ) {
//        log.info("getAllVendedores");

        Integer cia = (Integer) request.getSession().getAttribute("cia");
        if (cia == null) {
            return new ModelAndView("redirect:/");
        }


        ModelAndView mav = new ModelAndView("./vendedor/vendedor-list");
        List<Company> all = companyService.findAll();
        mav.addObject("companies", all);

        Company company = all.stream().filter(c->c.getId()==cia).findFirst().orElse(null);

        if(isNull(company)){
            mav = new ModelAndView("./vendedor/principal");
            return mav;
        }

        request.getSession().setAttribute("cia", cia);
        request.getSession().setAttribute("ciaNombre", company.getCompany());

//        Map<Integer, String> collectVendedores = vendedorService.findAllByCia(cia).stream().collect(Collectors.toMap(Vendedor::getId, Vendedor::getNombreVendedor));
        List<VendedorVentasDto> ventas;
        String[] split;
        if(isNull(fechaDesde) || fechaDesde.isEmpty()){
            split = new String[2];
            split[0] = LocalDate.now().getYear()+"";
            split[1] = LocalDate.now().getMonthValue()+"";
        }else{
            split = fechaDesde.split("-");
        }
        ventas =  vendedorService.findVentasCia(cia).stream().filter(f->f.getCia()==cia && f.getMes()==Integer.parseInt(split[1]) && f.getPeriodo()==Integer.parseInt(split[0])).toList();
        BigDecimal reduce = ventas.stream().map(VendedorVentasDto::getVenta).reduce(BigDecimal.ZERO, (subtotal, element) -> subtotal.add(element));
        mav.addObject("list", ventas);
        mav.addObject("totalVentas", cambioFormatoAEstandar(reduce.toString()));
        return mav;
    }

}
