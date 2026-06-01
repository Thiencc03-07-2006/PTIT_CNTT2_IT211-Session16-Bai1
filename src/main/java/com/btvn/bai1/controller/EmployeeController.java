package com.btvn.bai1.controller;
import com.btvn.bai1.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @GetMapping
    public List<Employee> getAllEmployees() {
        return Arrays.asList(
                new Employee(1L, "Nguyen Van A", 1500.0),
                new Employee(2L, "Tran Thi B", 2000.0),
                new Employee(3L, "Dao Truong Son", 2500.0)
        );
    }
}
