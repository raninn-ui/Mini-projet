package com.ranine.employee.service;

import com.ranine.employee.dto.CompanyDto;
import org.springframework.stereotype.Component;

@Component
public class CompFallback implements APIClient{

    @Override
    public CompanyDto getComByCode(String companyCode) {
        return null;
    }
}
