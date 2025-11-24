package com.profile.service.servce;

import com.profile.service.dto.DepartmentDto;
import com.profile.service.dto.EmpProfile;
import com.profile.service.dto.EmployeeDto;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ProfileService {
    @Autowired
    private RestTemplate restTemplate;

    @CircuitBreaker(name = "profile-service",fallbackMethod = "backEndServiceFallBack")
    public EmpProfile getDetails(Long id) {
        EmpProfile response = new EmpProfile();
        EmployeeDto empResponse =
                restTemplate.getForObject("http://employee-service/api/employees/1", EmployeeDto.class);
        DepartmentDto departmentResponse =
                restTemplate.getForObject("http://department-service/api/departments/1", DepartmentDto.class);

        response.setId(empResponse.getId());
        response.setName(empResponse.getName());
        response.setEmail(empResponse.getEmail());
        response.setDepartment(departmentResponse.getName());
        response.setLocation(departmentResponse.getLocation());

        return response;
    }
    public EmpProfile backEndServiceFallBack(Exception ex){
        EmpProfile response = new EmpProfile();
        response.setName(ex.getMessage());
        return response;
    }
}
