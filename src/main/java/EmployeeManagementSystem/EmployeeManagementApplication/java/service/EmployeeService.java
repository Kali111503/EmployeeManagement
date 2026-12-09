
package EmployeeManagementSystem.EmployeeManagementApplication.java.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import EmployeeManagementSystem.EmployeeManagementApplication.java.dto.EmployeeRequestDTO;
import EmployeeManagementSystem.EmployeeManagementApplication.java.dto.EmployeeResponseDTO;
import EmployeeManagementSystem.EmployeeManagementApplication.java.entity.Employee;
import EmployeeManagementSystem.EmployeeManagementApplication.java.repositary.EmployeeRepositary;
import EmployeeManagementSystem.EmployeeManagementApplication.java.Exception.ResourceNotFoundException;

@Service
public class EmployeeService {

    private final EmployeeRepositary employeeRepository;

    public EmployeeService(EmployeeRepositary employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // Convert Entity to Response DTO
    private EmployeeResponseDTO convertToDTO(Employee employee) {

        EmployeeResponseDTO dto = new EmployeeResponseDTO();

        dto.setEmpId(employee.getEmpId());
        dto.setEmpName(employee.getEmpName());
        dto.setEmpEmail(employee.getEmpEmail());
        dto.setEmpSalary(employee.getEmpSalary());
        dto.setEmpDepartment(employee.getEmpDepartment());
        dto.setEmpAddress(employee.getEmpAddress());

        return dto;
    }

    // Add Employee
    public EmployeeResponseDTO addEmployee(EmployeeRequestDTO request) {

        Employee employee = new Employee();

        employee.setEmpName(request.getEmpName());
        employee.setEmpEmail(request.getEmpEmail());
        employee.setEmpSalary(request.getEmpSalary());
        employee.setEmpDepartment(request.getEmpDepartment());
        employee.setEmpAddress(request.getEmpAddress());

        Employee savedEmployee = employeeRepository.save(employee);

        return convertToDTO(savedEmployee);
    }

    // Get All Employees
    public List<EmployeeResponseDTO> getAllEmployees() {

        return employeeRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get Employee By ID
    public EmployeeResponseDTO getEmployeeById(Integer id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Employee not found with ID: " + id));

        return convertToDTO(employee);
    }

    // Update Employee
    public EmployeeResponseDTO updateEmployee(
            Integer id, EmployeeRequestDTO request) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Employee not found with ID: " + id));

        employee.setEmpName(request.getEmpName());
        employee.setEmpEmail(request.getEmpEmail());
        employee.setEmpSalary(request.getEmpSalary());
        employee.setEmpDepartment(request.getEmpDepartment());
        employee.setEmpAddress(request.getEmpAddress());

        Employee updatedEmployee = employeeRepository.save(employee);

        return convertToDTO(updatedEmployee);
    }

    // Delete Employee
    public String deleteEmployee(Integer id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Employee not found with ID: " + id));

        employeeRepository.delete(employee);

        return "Employee deleted successfully with ID: " + id;
    }
}
