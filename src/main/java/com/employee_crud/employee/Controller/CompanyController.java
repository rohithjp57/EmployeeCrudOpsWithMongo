package com.employee_crud.employee.Controller;

import com.employee_crud.employee.Model.Company;
import com.employee_crud.employee.Model.EmployeeAsset;
import com.employee_crud.employee.Service.AssetService;
import com.employee_crud.employee.Service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/company")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    // Create
    @PostMapping
    public ResponseEntity<Company> create(@RequestBody Company company) {
        return ResponseEntity.ok(companyService.createCompany(company));
    }

    // Read all
    @GetMapping
    public ResponseEntity<List<Company>> getAll() {
        return ResponseEntity.ok(companyService.getAllCompanies());
    }

    // Read by ID
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Company>> getById(@PathVariable String id) {
        return ResponseEntity.ok(companyService.getCompanyById(id));
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<Company> update(@PathVariable String id, @RequestBody Company company) {
        return ResponseEntity.ok(companyService.updateCompany(id, company));
    }



    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        companyService.deleteCompany(id);
        return ResponseEntity.noContent().build();
    }



}


