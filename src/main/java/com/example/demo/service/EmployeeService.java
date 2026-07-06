package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.EmployeeEntity;
import com.example.demo.dao.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	EmployeeRepository repository;
	
	public EmployeeEntity saveEmployee(EmployeeEntity employee) {
		
		return repository.save(employee);
	}
	public List<EmployeeEntity> getAllEmployee(){
		return repository.findAll();
		
	}
	public EmployeeEntity getEmployeeById(int id) {
		Optional<EmployeeEntity> emp = repository.findById(id);
		return emp.orElse(null);
	}
	public EmployeeEntity updateEmployee(int id,EmployeeEntity employee) {
		EmployeeEntity existing = repository.findById(id).orElse(null);
		if(existing != null) {
			existing.setName(employee.getName());
			existing.setName(employee.getEmail());
			existing.setName(employee.getSalary());
		    return repository.save(existing);
		}
		return null;	
	}
	public String deleteEmployee(int id) {
		repository.deleteById(id);
		return "Employee deleted";
	}
}