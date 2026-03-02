package com.example.demo.controller;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
    public Employee findByName(String name);

    @Modifying
    @Transactional
    @Query(value = "update employee set salary=:newsalary where salary=:oldsalary",nativeQuery = true)
    public int updateBySalary(@Param("oldsalary") double oldsalary,@Param("newsalary") double newsalary);
}
