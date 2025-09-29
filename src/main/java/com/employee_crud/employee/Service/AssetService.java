package com.employee_crud.employee.Service;


import com.employee_crud.employee.Model.EmployeeAsset;
import com.employee_crud.employee.Repository.AssetRepository;
import com.employee_crud.employee.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AssetService {

    @Autowired
    private AssetRepository assetRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    // Create
    public EmployeeAsset createAsset(EmployeeAsset asset) {
        return assetRepository.save(asset);
    }

    // Read all
    public List<EmployeeAsset> getAllAssets() {
        return assetRepository.findAll();
    }

    // Read by ID
    public EmployeeAsset getAssetById(String id) {
        return assetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asset not found with id: " + id));
    }

    // Update
    public EmployeeAsset updateAsset(String id, EmployeeAsset updatedAsset) {
        EmployeeAsset existing = assetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asset not found with id: " + id));
        updatedAsset.setId(existing.getId());
        return assetRepository.save(updatedAsset);
    }

    // Delete
    public void deleteAsset(String id) {
        assetRepository.deleteById(id);
    }

    // Get assets by employee name
    public Optional<List<EmployeeAsset>> getAssetsByEmployeeName(String name) {
        return employeeRepository.findByName(name)
                .map(emp -> assetRepository.findByEmployeeId(emp.getId()))
                .orElseThrow(() -> new RuntimeException("Employee not found with name: " + name));
    }
}
