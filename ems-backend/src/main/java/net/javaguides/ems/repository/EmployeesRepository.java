package net.javaguides.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import net.javaguides.ems.entity.Employee;

public interface EmployeesRepository extends JpaRepository<Employee,Long> {



}
