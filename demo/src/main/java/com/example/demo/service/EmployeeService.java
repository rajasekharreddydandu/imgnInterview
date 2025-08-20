package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entities.Employee;
import com.example.demo.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeService {

	private final EmployeeRepository empRepo;
	public void saveEmployee(Employee employee) {
		log.debug("saving Employee");
		empRepo.save(employee);
	}

	public Employee getEmployeeById(int id) {
		log.debug("Get Employee by Id");
		Employee employee =empRepo.findById(id);
		return employee;
	}
	
	public Employee getEmployeeByName(String name) {
		log.debug("Get Employee by name");
		Employee employee =empRepo.findByName(name);
		return employee;
	}
	
	public void getEmployes() {
		log.debug("Get Employes");
		List<Employee> employee =empRepo.findAll();
//		return employee;
	}

}
