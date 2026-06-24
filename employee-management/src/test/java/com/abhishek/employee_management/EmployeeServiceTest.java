package com.abhishek.employee_management;

import com.abhishek.employee_management.entity.Employee;
import com.abhishek.employee_management.repository.EmployeeRepository;
import com.abhishek.employee_management.service.EmployeeServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @Test
    void testCreateEmployee() {

        Employee employee = new Employee(
                1L,
                "Abhishek",
                "abhishek@gmail.com",
                "AIML",
                50000.0
        );

        when(employeeRepository.save(employee))
                .thenReturn(employee);

        Employee savedEmployee =
                employeeService.createEmployee(employee);

        assertNotNull(savedEmployee);
        assertEquals("Abhishek",
                savedEmployee.getName());

        verify(employeeRepository,
                times(1)).save(employee);
    }

    @Test
    void testGetEmployeeById() {

        Employee employee = new Employee(
                1L,
                "Abhishek",
                "abhishek@gmail.com",
                "AIML",
                50000.0
        );

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        Employee foundEmployee =
                employeeService.getEmployeeById(1L);

        assertNotNull(foundEmployee);
        assertEquals("Abhishek",
                foundEmployee.getName());
    }

    @Test
    void testDeleteEmployee() {

        Employee employee = new Employee(
                1L,
                "Abhishek",
                "abhishek@gmail.com",
                "AIML",
                50000.0
        );

        when(employeeRepository.findById(1L))
                .thenReturn(Optional.of(employee));

        employeeService.deleteEmployee(1L);

        verify(employeeRepository,
                times(1)).delete(employee);
    }
}