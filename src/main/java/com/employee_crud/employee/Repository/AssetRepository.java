package com.employee_crud.employee.Repository;

import com.employee_crud.employee.Model.Employee;
import com.employee_crud.employee.Model.EmployeeAsset;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface AssetRepository extends MongoRepository<EmployeeAsset,String> {

    Optional<List<EmployeeAsset>> findByEmployeeId(String id);
}
