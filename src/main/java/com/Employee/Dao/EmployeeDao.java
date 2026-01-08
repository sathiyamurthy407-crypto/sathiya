package com.Employee.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Employee.Entity.EmployeeEntity;
import com.Employee.Repository.EmployeeRepository;

@Repository
public class EmployeeDao {
	@Autowired
	EmployeeRepository er;
	
	public String postAll(List <EmployeeEntity> e) {
		er.saveAll(e);
		return "saved successfully";
	}
	public List<EmployeeEntity> getAll() {
		return er.findAll();
	}
	public EmployeeEntity getById(Integer a) {
		return er.findById(a).orElse(null);
	}
	public   String DeleteById (Integer a) {
		er.deleteById(a);
		
		return  "Delete successfully";
	}
	public String update (EmployeeEntity e, Integer a) {
		EmployeeEntity x=er.findById(a).get();
		x.setName(e.getName());
		x.setAge(e.getAge());
		x.setSalary(e.getSalary());
		x.setGender(e.getGender());
		x.setExperience(e.getExperience());
		er.save(x);
		return "update successfully";
	}
public String updatesalary(EmployeeEntity e, Integer a) {
	EmployeeEntity x=er.findById(a).get();
	x.setSalary(e.getSalary());
	er.save(x);
	return "update successfully";
}   //queries  
public int getMax() {
	return er.getMax();
}
public List<String >getname() {
	return er.getname();
}
public EmployeeEntity getequal() {
	return er.getequal();
}
public EmployeeEntity salaryemployee() {
	return er.salaryemployee();
}
public List<EmployeeEntity> getbetween() {
	return er.getbetween();
} //queries2  
public List<EmployeeEntity> getNameDetail(String a) {
	return er.getNameDetail(a);
}
public List<EmployeeEntity>getSalaryDetail (int a, int b){
	return er.getSalaryDetail(a,b);
}
public List<EmployeeEntity> getnamedetail (String a) {
	return er.getnamedetail(a);
}
public List<EmployeeEntity>getnativequery (String a) {
	return er.getnativequery(a);
}
} 


