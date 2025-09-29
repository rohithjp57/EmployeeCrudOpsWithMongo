package com.employee_crud.employee.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@NoArgsConstructor
@AllArgsConstructor
@Data
@Document(collection = "employee")
public class Employee {

    @Id
    private String id;
    private String name;
    private String department;
    private String location;
    private double salary;


}
