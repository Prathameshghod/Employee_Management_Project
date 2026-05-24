package com.prathamesh.restapi.employee_management.emp_Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prathamesh.restapi.employee_management.emp_Repository.emp_Repository;
import com.prathamesh.restapi.employee_management.employee.Employee;

@Service
public class emp_Service {
    @Autowired
    private emp_Repository repository;

    public Employee saveEmployee(Employee emp) {
        return repository.save(emp);
    }

    public List<Employee> getEmployees() {
        return repository.getAllEmployees();
    }

    public Employee getEmployeeById(int id) {
        return repository.findById(id);
    }

    public String deleteEmployee(int id) {	
        repository.delete(id);
        return "Employee removed !! " + id;
    }

    public Employee updateEmployee(Employee emp) {
       return repository.update(emp);
    }
}