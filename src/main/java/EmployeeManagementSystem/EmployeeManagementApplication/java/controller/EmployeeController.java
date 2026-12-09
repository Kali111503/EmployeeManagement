
package EmployeeManagementSystem.EmployeeManagementApplication.java.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import EmployeeManagementSystem.EmployeeManagementApplication.java.dto.EmployeeRequestDTO;
import EmployeeManagementSystem.EmployeeManagementApplication.java.dto.EmployeeResponseDTO;
import EmployeeManagementSystem.EmployeeManagementApplication.java.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Add Employee
    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> addEmployee(
            @RequestBody EmployeeRequestDTO request) {

        return new ResponseEntity<>(
            employeeService.addEmployee(request),
            HttpStatus.CREATED
        );
    }

    // Get All Employees
    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployees() {

        return ResponseEntity.ok(
            employeeService.getAllEmployees()
        );
    }

    // Get Employee By ID
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
            employeeService.getEmployeeById(id)
        );
    }

    // Update Employee
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(
            @PathVariable Integer id,
            @RequestBody EmployeeRequestDTO request) {

        return ResponseEntity.ok(
            employeeService.updateEmployee(id, request)
        );
    }

    // Delete Employee
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
            employeeService.deleteEmployee(id)
        );
    }
}
