package com.prathamesh.restapi.employee_management.emp_Repository;

import java.util.*;
import com.prathamesh.restapi.employee_management.employee.Employee;
import org.springframework.stereotype.Repository;

@Repository
public class emp_Repository {

    private List<Employee> list = new ArrayList<Employee>();

    public emp_Repository() {
        createEmployees();
    }

    public List<Employee> createEmployees() {

        list = new ArrayList<>(List.of(
                new Employee(1, "Employee 1", "DS", 1000),
                new Employee(2, "Employee 2", "CSE", 2000),
                new Employee(3, "Employee 3", "AIML", 3000)
        ));

        return list;
    }

    public List<Employee> getAllEmployees() {
        return list;
    } 

    public Employee findById(int id) {

        for (Employee e:list) {

            if (e.getId() == id) {
                return e;
            }
        }

        return null;
    }

    public Employee save(Employee emp) {

        list.add(emp);

        return emp;
    }
    public String delete(Integer id) {

        list.removeIf(x -> x.getId() == id);

        return "Employee Deleted";
    }

    public Employee update(Employee emp) {

        int idx = 0;

        for (int i = 0; i < list.size(); i++) {

            if (list.get(i).getId() == emp.getId()) {

                idx = i;
                break;
            }
        }

        list.set(idx, emp);

        return emp;
    }
}