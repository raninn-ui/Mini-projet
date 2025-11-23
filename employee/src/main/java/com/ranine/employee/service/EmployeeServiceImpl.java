package com.ranine.employee.service;

import com.ranine.employee.dto.APIResponseDto;
import com.ranine.employee.dto.CompanyDto;
import com.ranine.employee.dto.EmployeeDto;
import com.ranine.employee.entities.Employee;
import com.ranine.employee.repos.EmployeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class EmployeeServiceImpl implements  EmployeeService{
    private EmployeeRepository employeeRepository;

    //private WebClient webClient;

    private APIClient apiClient;

    @Override
    public APIResponseDto getEmployeeById(Long id) {
        String cname;
        Employee employee = employeeRepository.findById(id).get();

        /*CompanyDto companyDto = webClient.get()
                .uri("http://localhost:8081/api/companies/" +
                        employee.getComCode())
                .retrieve()
                .bodyToMono(CompanyDto.class)
                .block();*/

        CompanyDto companyDto = apiClient.getComByCode(employee.getComCode());

        if (companyDto == null)
            cname = "Undefined";
        else
            cname = companyDto.getComName();


        EmployeeDto employeeDto = new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getComCode(),
                cname
        );

        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setEmployeeDto(employeeDto);
        apiResponseDto.setCompanyDto(companyDto);
        return apiResponseDto;
    }
}
