package com.Employee.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Employee.Entity.EmployeeEntity;

public interface EmployeeRepository  extends JpaRepository <EmployeeEntity,Integer>{
	@Query (value="Select max(salary) from employeedb.employee", nativeQuery=true)
	public int getMax();
	@Query (value="Select name from employeedb.employee",nativeQuery=true)
	public List< String >getname();
	@Query (value="Select * from employee where salary=40000",nativeQuery=true)
	public EmployeeEntity getequal();
	@Query (value="Select * from employee where salary=(select max(salary) from employee)", nativeQuery=true)
	public EmployeeEntity salaryemployee();
	@Query (value="select * from employee where salary between 30000 and 50000",nativeQuery=true)
	public List<EmployeeEntity> getbetween();  
	@Query (value ="select * from employee where name=?1",nativeQuery=true)
	public List<EmployeeEntity> getNameDetail(String a);
	@Query (value ="Select * from employee where salary between ?1 and ?2", nativeQuery=true)
	public List<EmployeeEntity>getSalaryDetail(int a, int b );
	@Query (value="select e from EmployeeEntity e where e.name=?1")
	public List<EmployeeEntity> getnamedetail(String a); 
	@Query (value="select *from employee where name=:a", nativeQuery=true)
	public List<EmployeeEntity>getnativequery(@Param("a") String a);

}
