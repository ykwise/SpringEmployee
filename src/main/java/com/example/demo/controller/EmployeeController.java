package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.EmployeeEntity;
import com.example.demo.service.EmployeeService;

@RestController //mvp 
@RequestMapping("/employee")
public class EmployeeController {
	
	@Autowired 
	EmployeeService service;
	

	@PostMapping("/save")
	public EmployeeEntity save(@RequestBody EmployeeEntity employee) {
		return service.saveEmployee(employee);
		
	}
	@GetMapping("/getall")
	public List<EmployeeEntity> getAll(){
		return service.getAllEmployee();
		
	}
	@GetMapping("/{id}")
	public EmployeeEntity getById(@PathVariable int id) {
		return service.getEmployeeById(id);
		
	}
	@PutMapping("/update/{id}")
	public EmployeeEntity update(@PathVariable int id, @RequestBody EmployeeEntity employee) {
		return service.updateEmployee(id, employee);
		
	}
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable int id) {
		return service.deleteEmployee(id);
		
	}
}