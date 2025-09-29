package com.employee_crud.employee.Repository;

import com.employee_crud.employee.Model.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends MongoRepository<Employee,String> {
    List<Employee> findByLocation(String location);
    Optional<Employee> findTopByOrderBySalaryDesc();
    Optional<Employee> findByName(String name);
}
