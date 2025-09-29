package com.employee_crud.employee.Repository;

import com.employee_crud.employee.Model.Company;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface CompanyRepository extends MongoRepository<Company,String> {

}
