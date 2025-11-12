package com.ranine.employee.service;

import com.ranine.employee.dto.APIResponseDto;
import com.ranine.employee.dto.EmployeeDto;

public interface EmployeeService {
    APIResponseDto getEmployeeById(Long id);
}
