package com.example.demo.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Employee;
import com.example.demo.service.EmployeeService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
public class EmployeController {

	 private final EmployeeService empService; 
	 
	@GetMapping("/greets")
	public String greetings() {
		return "Good AfterNoon";
	}
	
	@PostMapping
	public void saveEmployee(@RequestBody Employee employee) {
		log.info("Add employee :{}",employee);
		empService.saveEmployee(employee);
	}
	
	@GetMapping("/empbyId/{id}")
	public Employee getEmployeById(@PathVariable("id") int id) {
		log.info("get employee by id :{}",id);
		Employee employee =empService.getEmployeeById(id);
		
		return employee;
	}
	
	@GetMapping("/empbyName/{name}")
	public Employee getEmployeByName(@PathVariable("name") String name) {
		log.info("get employee by name :{}",name);
		Employee employee =empService.getEmployeeByName(name);
		return employee;
	}
	
	@GetMapping
	public void  getEmployes() {
//		List<Employee>
		List<Integer> intdata = new ArrayList<>(Arrays.asList(1, 2, 2, 3, 4, 4, 5));
		System.out.println(intdata);
//		intdata.stream().collect(Collectors.toSet()).forEach(System.out::println);
		HashSet<Integer> set= new HashSet<>(intdata);
		System.out.println("Set values "+set);
//		empService.getEmployes();
//		return employee;
	}
	
	
	
}
