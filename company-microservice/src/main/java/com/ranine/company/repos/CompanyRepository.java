package com.ranine.company.repos;


import com.ranine.company.entities.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {
    Company findByComCode(String code);
}