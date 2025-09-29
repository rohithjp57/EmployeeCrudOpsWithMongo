package com.employee_crud.employee.Controller;

import com.employee_crud.employee.Model.Employee;
import com.employee_crud.employee.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController
{
    @Autowired
    private EmployeeService service;


    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee)
    {
        return service.createEmployee(employee);
    }

    @GetMapping
    public List<Employee> getAllEmployees()
    {
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmpById(@PathVariable String id)
    {
        return service.getEmployeeById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());

    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(@PathVariable String id,@RequestBody Employee employee)
    {
        Employee emp= service.updateEmployee(id,employee);
        if (emp!=null)
        {
            return ResponseEntity.ok(emp);
        }
        else
        {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable String id)
    {
        service.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/highest-salary")
    public ResponseEntity<Employee> highestSalary()
    {
        Employee emp= service.getEmployeeWithHighestSalary();
        if (emp!=null)
        {
            return ResponseEntity.ok(emp);
        }
        else
        {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<List<Employee>> getByLocation(@PathVariable String location)
    {
        return ResponseEntity.ok(service.getByLocation(location));
    }


}

