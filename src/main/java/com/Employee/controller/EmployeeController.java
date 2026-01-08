 package com.Employee.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Employee.Entity.EmployeeEntity;
import com.Employee.service.Employeeservice;

@RestController
@RequestMapping(value="/emp/api")
public class EmployeeController {
	@Autowired
	Employeeservice es;
	
	@PostMapping(value="/postAll")
	public String postAll(@RequestBody List<EmployeeEntity> e) {
		return es.postAll(e);
	}
	@GetMapping (value="/getAll")
	public List<EmployeeEntity> getAll() {
		return es.getAll();    
	}
	@GetMapping (value="/getByid/{a}")
	public EmployeeEntity getById(@PathVariable Integer a) {
		return es.getById(a);
		
	}
	@DeleteMapping (value="/deletebyid/{a}")
	public String DeleteById(@PathVariable Integer a) {
	return es.DeleteById(a);
	}
	@PutMapping (value="/updateById/{a}")
	public String update (@RequestBody EmployeeEntity e, @PathVariable Integer a) {
		return es.update(e,a);
	}
	@PatchMapping (value="/salary/{a}")   
	public String updatesalary (@RequestBody EmployeeEntity e, @PathVariable Integer a) {
		return es.updatesalary(e, a);    
	}       //service
	@GetMapping (value="/getMax")
	public int getMaxsalary() {
		return es.getMaxsalary();
	}
	@GetMapping(value="/getMaximum")
	public EmployeeEntity getMaxemployee() {
		return es.getMaxemployee();
	}
	@GetMapping(value="/getsort")
	public List< EmployeeEntity> getsortemp() {
		return es.getsortemp();
	}
	@GetMapping (value="/getcount")
	public Map<String,Long> getcount() {
		return es.getcount();
	}    //queries
	@GetMapping (value="/salarymax")
	public int getMax() {
		return es.getMax();	  
	}
	@GetMapping (value="/names")
	public List<String> getname() {
		return es.getname();
	}
	@GetMapping (value="/equalsalary")
	public EmployeeEntity getequal() {
		return es.getequal();
	}
	@GetMapping (value="/maxemployee")
	public EmployeeEntity salaryemployee() {
		return es.salaryemployee();
	}
	@GetMapping (value="/between")
	public List<EmployeeEntity> getbetween () {
		return es.getbetween();
	}
	@GetMapping (value="/getDetail/{a}")
	public List<EmployeeEntity> getNameDetail(@ PathVariable String a) {
		return es.getNameDetail(a);
	}
	@GetMapping (value= "/getDetails/{a}/{b}")
	public List<EmployeeEntity> getSalaryDetail(@PathVariable int a,@PathVariable int b) {
		return es.getSalaryDetail(a,b);
	}
	@GetMapping (value ="/getdetail/{a}")
	public List<EmployeeEntity> getnamedetail (@PathVariable String a) {
		return es.getnamedetail(a);
	}
	@GetMapping (value ="/getnative/{a}")
	public List<EmployeeEntity> getnativequery (@PathVariable String a) {
		return es.getnativequery(a);
	}
	}
	

