package net.javaguides.ems.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import lombok.AllArgsConstructor;
import net.javaguides.ems.dto.EmployeeDto;
import net.javaguides.ems.entity.Employee;
import net.javaguides.ems.exception.ResourceNotFoundException;
import net.javaguides.ems.mapper.EmployeeMapper;
import net.javaguides.ems.repository.EmployeesRepository;
import net.javaguides.ems.service.EmployeeService;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
	private EmployeesRepository employeesRepository;

	@Override
	public EmployeeDto createEmployee(EmployeeDto employeeDto) {
		Employee employee = EmployeeMapper.mapTOEmployee(employeeDto);
		Employee savedEmployee = employeesRepository.save(employee);
		return EmployeeMapper.mapTOEmployeeDto(savedEmployee);

	}

	@Override
	public EmployeeDto getEmployeeById(Long employeeId) {
		Employee employee = employeesRepository.findById(employeeId).orElseThrow(
				() -> new ResourceNotFoundException("EmployeeId is not exist with given id :" + employeeId));
		return EmployeeMapper.mapTOEmployeeDto(employee);
	}

	public List<EmployeeDto> getAllEmployees() {
		List<Employee> employees = employeesRepository.findAll();
		return employees.stream().map((employee) -> EmployeeMapper.mapTOEmployeeDto(employee))
				.collect(Collectors.toList());

	}

	@Override
	public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updateEmployee) {
		Employee employee = employeesRepository.findById(employeeId).orElseThrow(
				() -> new ResourceNotFoundException("EmployeeId is not exist with given id : " + employeeId));
		employee.setFirstName(updateEmployee.getFirstName());
		employee.setLastName(updateEmployee.getLastName());
		employee.setEmail(updateEmployee.getEmail());

		Employee updatedEmployeeObj = employeesRepository.save(employee);

		return EmployeeMapper.mapTOEmployeeDto(updatedEmployeeObj);

	}

	@Override
	public void deleteEmployee(Long employeeId) {

		Employee employee = employeesRepository.findById(employeeId).orElseThrow(
				() -> new ResourceNotFoundException("EmployeeId is not exist with given id :" + employeeId));

		employeesRepository.delete(employee);
	}
}
