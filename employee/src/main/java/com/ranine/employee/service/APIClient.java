package com.ranine.employee.service;

import com.ranine.employee.dto.CompanyDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(url = "http://localhost:8081", value = "COMPANY")
@FeignClient(name = "COMPANY")
//@FeignClient(name = "COMPANY",fallback = CompFallback.class)

public interface APIClient {
    @GetMapping("api/companies/{company-code}")
    CompanyDto getComByCode(@PathVariable("company-code") String companyCode);
}