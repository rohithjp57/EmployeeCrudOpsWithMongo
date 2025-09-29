package com.employee_crud.employee.Controller;


import com.employee_crud.employee.Model.EmployeeAsset;
import com.employee_crud.employee.Service.AssetService;
import org.apache.el.stream.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/assets")
public class AssetController {

    @Autowired
    private AssetService assetService;

    // Create
    @PostMapping
    public ResponseEntity<EmployeeAsset> create(@RequestBody EmployeeAsset asset) {
        return ResponseEntity.ok(assetService.createAsset(asset));
    }

    // Read all
    @GetMapping
    public ResponseEntity<List<EmployeeAsset>> getAll() {
        return ResponseEntity.ok(assetService.getAllAssets());
    }

    // Read by ID
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeAsset> getById(@PathVariable String id) {
        return ResponseEntity.ok(assetService.getAssetById(id));
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeAsset> update(@PathVariable String id, @RequestBody EmployeeAsset asset) {
        return ResponseEntity.ok(assetService.updateAsset(id, asset));
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        assetService.deleteAsset(id);
        return ResponseEntity.noContent().build();
    }

    // Custom API: Get assets by employee name
    @GetMapping("/by-name/{employeeName}")
    public ResponseEntity<List<EmployeeAsset>> getAssets(@PathVariable String employeeName) {
        return assetService.getAssetsByEmployeeName(employeeName)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }


}

