package com.pizzati.clientes.repository;

import com.pizzati.clientes.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompanyRepository extends JpaRepository<Company, Integer> {
    List<Company> findAllByOrderByCompany();

}
