package com.ranine.company.service;

import com.ranine.company.dto.CompanyDto;

public interface CompanyService {
    CompanyDto getCompanyByCode(String code);
}
