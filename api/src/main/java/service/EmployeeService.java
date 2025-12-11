package com.challenge.api.service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
        initializeMockEmployees();
    }

    private void initializeMockEmployees() {

        Employee emp1 = new EmployeeImpl();
        emp1.setUuid(UUID.randomUUID());
        emp1.setFirstName("John");
        emp1.setLastName("Doe");
        emp1.setFullName("John Doe");
        emp1.setSalary(60000);
        emp1.setAge(30);
        emp1.setJobTitle("Software Engineer");
        emp1.setEmail("john.doe@example.com");
        emp1.setContractHireDate(Instant.now());
        employees.add(emp1);

        Employee emp2 = new EmployeeImpl();
        emp2.setUuid(UUID.randomUUID());
        emp2.setFirstName("Jane");
        emp2.setLastName("Doe");
        emp2.setFullName("Jane Doe");
        emp2.setSalary(70000);
        emp2.setAge(35);
        emp2.setJobTitle("Software Engineer");
        emp2.setEmail("jane.doe@example.com");
        emp2.setContractHireDate(Instant.now());
        employees.add(emp2);

        Employee emp3 = new EmployeeImpl();
        emp3.setUuid(UUID.randomUUID());
        emp3.setFirstName("Jill");
        emp3.setLastName("Doe");
        emp3.setFullName("Jill Doe");
        emp3.setSalary(65000);
        emp3.setAge(28);
        emp3.setJobTitle("Software Engineer");
        emp3.setEmail("jill.doe@example.com");
        emp3.setContractHireDate(Instant.now());
        employees.add(emp3);
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public Employee getEmployeeByUuid(UUID uuid) {
        for (Employee emp : employees) {
            if (emp.getUuid().equals(uuid)) {
                return emp;
            }
        }
        return null;
    }

    public Employee createEmployee(Employee employee) {
        employees.add(employee);
        return employee;
    }
}
