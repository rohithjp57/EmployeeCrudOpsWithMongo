package com.employee_crud.employee.Repository;

import com.employee_crud.employee.Model.EmployeeReview;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends MongoRepository<EmployeeReview,String> {
    Optional<List<EmployeeReview>> findAllByOrderByRatingDesc();
}
