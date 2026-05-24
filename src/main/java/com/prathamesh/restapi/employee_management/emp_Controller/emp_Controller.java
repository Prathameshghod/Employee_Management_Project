package com.prathamesh.restapi.employee_management.emp_Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.prathamesh.restapi.employee_management.emp_Service.emp_Service;
import com.prathamesh.restapi.employee_management.employee.Employee;

@RestController
@RequestMapping("/api/v1/employees")
public class emp_Controller {

    @Autowired
    private emp_Service service;

    @PostMapping("/add")
    public Employee addEmployee(@RequestBody Employee emp) {
        return service.saveEmployee(emp);
    }

    @GetMapping("/all")
    public List<Employee> findAllEmployees() {
        return service.getEmployees();
    }

    @GetMapping("/find/{id}")
    public Employee findEmployeeById(@PathVariable int id) {
        return service.getEmployeeById(id);
    }

    @PutMapping("/update")
    public Employee updateEmployee(@RequestBody Employee emp) {
        return service.updateEmployee(emp);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return service.deleteEmployee(id);
    }
}

/* Final API URLs 🌐   
Method			URL
GET			/api/v1/employees/all
GET			/api/v1/employees/find/1
POST		/api/v1/employees/add
PUT			/api/v1/employees/update
DELETE		/api/v1/employees/delete/1
 */