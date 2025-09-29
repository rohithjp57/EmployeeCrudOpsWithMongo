package com.employee_crud.employee.Service;

import com.employee_crud.employee.Model.Company;
import com.employee_crud.employee.Model.Employee;
import com.employee_crud.employee.Repository.CompanyRepository;
import com.employee_crud.employee.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentMap;

@Service
public class CompanyService {
    @Autowired
    CompanyRepository repository;

    public Company createCompany(Company company) {
        return repository.save(company);
    }

    public Optional<Company> getCompanyById(String id) {
        return repository.findById(id);
    }

    public List<Company> getAllCompanies() {
        return repository.findAll();
    }

    public Company updateCompany(String id, Company companyDetails) {
        return repository.findById(id).map(company -> {
            company.setName(companyDetails.getName());
            company.setAddress(companyDetails.getAddress());
            return repository.save(company);
        }).orElse(null);
    }

    public void deleteCompany(String id)
    {
        repository.deleteById(id);
    }




}
