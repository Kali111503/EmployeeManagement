
package EmployeeManagementSystem.EmployeeManagementApplication.java.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import EmployeeManagementSystem.EmployeeManagementApplication.java.entity.Employee;

public interface EmployeeRepositary extends JpaRepository<Employee, Integer> {

}
