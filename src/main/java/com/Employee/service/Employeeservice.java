package com.Employee.service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Employee.Dao.EmployeeDao;
import com.Employee.Entity.EmployeeEntity;

@Service
public class Employeeservice {
	@Autowired
	EmployeeDao ed;
	public String postAll(List<EmployeeEntity> e) {
		return ed.postAll(e);
	}
	public List<EmployeeEntity> getAll() {
		return ed.getAll();
	}
public EmployeeEntity getById(Integer a) {
	return ed.getById(a);
}
public String DeleteById(Integer a) {
	return ed.DeleteById(a);
	
}
public String update (EmployeeEntity e, Integer a) {
	return ed.update(e,a);
}
public String updatesalary(EmployeeEntity e, Integer a) {
	return ed.updatesalary(e, a);
}      //service
public int getMaxsalary() {
	List<EmployeeEntity> x=ed.getAll();
	return x.stream().map(y->y.getSalary()).max(Comparable::compareTo).get();
}
public EmployeeEntity getMaxemployee() {
	List<EmployeeEntity> z=ed.getAll();
	return z.stream().sorted(Comparator.comparing(EmployeeEntity::getSalary).reversed()).findFirst().get();
	
}
public List< EmployeeEntity> getsortemp() {
	List<EmployeeEntity> g=ed.getAll();
	return g.stream().sorted(Comparator.comparing(EmployeeEntity::getName)).toList();
}
public Map<String,Long> getcount() {
	List<EmployeeEntity> h=ed.getAll();
	return h.stream().collect(Collectors.groupingBy(x->x.getGender(),Collectors.counting()));
}   //queries
public int getMax() {
	return ed.getMax();
}
public List< String> getname() {
	return ed.getname();
}
public EmployeeEntity getequal() {
	return ed.getequal();
}
public EmployeeEntity salaryemployee() {
	return ed.salaryemployee();
}
public List<EmployeeEntity> getbetween() {
	return ed.getbetween();
}
public List<EmployeeEntity> getNameDetail (String a) {
	return ed.getNameDetail(a);
}
public List<EmployeeEntity> getSalaryDetail(int  a, int  b) {
	return ed.getSalaryDetail(a,b);
}
public List<EmployeeEntity> getnamedetail(String a) {
	return ed.getnamedetail(a);
			}
public List<EmployeeEntity> getnativequery(String a) {
	return ed.getnativequery(a);
}
}
