package com.employee_crud.employee.Service;

import com.employee_crud.employee.Model.Employee;
import com.employee_crud.employee.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    @Autowired
    EmployeeRepository repository;

    public Employee createEmployee(Employee employee) {
        return repository.save(employee);
    }

    public Optional<Employee> getEmployeeById(String id) {
        return repository.findById(id);
    }

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Employee updateEmployee(String id, Employee employeeDetails) {
        return repository.findById(id).map(employee -> {
            employee.setName(employeeDetails.getName());
            employee.setDepartment(employeeDetails.getDepartment());
            employee.setSalary(employeeDetails.getSalary());
            employee.setLocation((employeeDetails.getLocation()));
            return repository.save(employee);
        }).orElse(null);
    }

    public void deleteEmployee(String id) {
        repository.deleteById(id);
    }

    public Employee getEmployeeWithHighestSalary() {
        return repository.findTopByOrderBySalaryDesc().orElseThrow();
    }

    public Optional<Employee> getByName(String name)
    {
       return repository.findByName(name);
    }

    public List<Employee> getByLocation(String location)
    {
        return repository.findByLocation(location);
    }

}
