package com.employee_crud.employee.Model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Document(collection = "asset")
public class EmployeeAsset {

    @Id
    private String id;
    private String employeeId;
    private String assetType;
    private String assetName;
}
