package com.employee_crud.employee.Service;

import com.employee_crud.employee.Model.EmployeeAsset;
import com.employee_crud.employee.Model.EmployeeReview;
import com.employee_crud.employee.Repository.AssetRepository;
import com.employee_crud.employee.Repository.EmployeeRepository;
import com.employee_crud.employee.Repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    // Create
    public EmployeeReview createReview(EmployeeReview employeeReview) {
        return reviewRepository.save(employeeReview);
    }

    // Read all
    public List<EmployeeReview> getAllReviews() {
        return reviewRepository.findAll();
    }

    // Read by ID
    public EmployeeReview getReviewById(String id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
    }

    // Update
    public EmployeeReview updateReview(String id, EmployeeReview employeeReview) {
        EmployeeReview existing = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
        employeeReview.setId(existing.getId());
        return reviewRepository.save(employeeReview);
    }

    // Delete
    public void deleteReview(String id) {
        reviewRepository.deleteById(id);
    }

    //list of reviews in descending order
    public Optional<List<EmployeeReview>> listOfReviews()
    {
        return reviewRepository.findAllByOrderByRatingDesc();
    }
}

