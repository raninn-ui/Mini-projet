package com.ranine.company.service;


import com.ranine.company.dto.CompanyDto;
import com.ranine.company.entities.Company;
import com.ranine.company.repos.CompanyRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class CompanyServiceImpl implements CompanyService{
    @Autowired
    CompanyRepository companyRepository;

    @Override
    public CompanyDto getCompanyByCode (String code){
        Company comp = companyRepository.findByComCode(code);

        CompanyDto companyDto = new CompanyDto(
                comp.getId(),
                comp.getComName(),
                comp.getComCode()
        );
        return companyDto;
    }
}
