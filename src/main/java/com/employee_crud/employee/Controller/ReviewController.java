package com.employee_crud.employee.Controller;

import com.employee_crud.employee.Model.EmployeeReview;
import com.employee_crud.employee.Service.ReviewService;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    // Create
    @PostMapping
    public ResponseEntity<EmployeeReview> createReview(@RequestBody EmployeeReview review) {
        return ResponseEntity.ok(reviewService.createReview(review));
    }

    // Read all
    @GetMapping
    public ResponseEntity<List<EmployeeReview>> getAllReviews() {
        return ResponseEntity.ok(reviewService.getAllReviews());
    }

    // Read by ID
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeReview> getById(@PathVariable String id) {
        return ResponseEntity.ok(reviewService.getReviewById(id));
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeReview> updateReview(@PathVariable String id, @RequestBody EmployeeReview review) {
        return ResponseEntity.ok(reviewService.updateReview(id,review));
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        reviewService.deleteReview(id);
        return ResponseEntity.noContent().build();
    }

    // Review list Highest to lowest
    @GetMapping("/review-list-highest-to-lowest")
    public ResponseEntity<Optional<List<EmployeeReview>>> getReviews() {
        Optional<List<EmployeeReview>> reviews = reviewService.listOfReviews();
        return ResponseEntity.ok(reviews);
    }

}

