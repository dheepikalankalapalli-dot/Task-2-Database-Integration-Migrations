package com.example.demo;

import jakarta.persistence.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@SpringBootApplication
public class EmployeeManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmployeeManagementApplication.class, args);
    }

    @Entity
    @Table(name = "employees")
    public static class Employee {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;
        private String email;
        private String department;

        public Employee() {
        }

        public Employee(Long id, String name, String email, String department) {
            this.id = id;
            this.name = name;
            this.email = email;
            this.department = department;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getDepartment() {
            return department;
        }

        public void setDepartment(String department) {
            this.department = department;
        }
    }

    public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    }

    @RestController
    @RequestMapping("/employees")
    public static class EmployeeController {

        private final EmployeeRepository repository;

        public EmployeeController(EmployeeRepository repository) {
            this.repository = repository;
        }

        @GetMapping
        public List<Employee> getAllEmployees() {
            return repository.findAll();
        }

        @PostMapping
        public Employee addEmployee(@RequestBody Employee employee) {
            return repository.save(employee);
        }
    }
}
