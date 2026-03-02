package com.example.demo.controller;

import com.example.demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class Practice {

    @Autowired
    EmployeeRepository employeeRepository;

    @GetMapping("/data/{name}")
    public String getData(@PathVariable String name){
        return "hello "+name;
    }

    @GetMapping("/reqdata")
    public String getData1(@RequestParam String name,@RequestParam int id){
        System.out.println(name+" "+id);
        return "req param data";
    }

    @PostMapping("/save")
    public String saveData(@RequestBody Employee emp){
        employeeRepository.save(emp);
        return "data saved successfully";
    }

    @GetMapping("/getemp/{id}")
    public Employee getEmployee(@PathVariable int id){
        Optional<Employee> e=employeeRepository.findById(id);
        if(e.isPresent()){
            return e.get();
        }else {
            return null;
        }
    }

    @GetMapping("/getall")
    public List<Employee> getAllEmployee(){
        List<Employee> employees=employeeRepository.findAll();
        return employees;
    }

    @PutMapping("/update/{id}")
    public String updateEmployee(@PathVariable int id,@RequestBody Employee e){
        Employee employee=getEmployee(id);
        employee.setId(e.getId());
        employee.setName(e.getName());
        employee.setSalary(e.getSalary());
        employeeRepository.save(employee);
        return "data updated";
    }

    @PatchMapping("/updata-field/{id}")
    public String updateField(@PathVariable int id,@RequestBody Employee e){
        Employee employee=getEmployee(id);
        System.out.println(e);
        if(employee!=null){
            if(e.getName()!=null){
                employee.setName(e.getName());
            }else if (e.getId()!=0){
                employee.setId(e.getId());
            }else if(e.getSalary()!=0.0){
                employee.setSalary(e.getSalary());
            }
            employeeRepository.save(employee);
            return "data updated";
        }else {
            throw new EmployeeNotFoundException("Employee not found id: "+id);
        }
    }

    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable int id){
        Employee emp=getEmployee(id);
        employeeRepository.delete(emp);
        return "data deleted successfully";
    }

    @GetMapping("/getbyname/{name}")
    public Employee findEmployee(@PathVariable String name){
        return employeeRepository.findByName(name);
    }

    @PutMapping("/update-sal")
    public String updateSalaryByRepo(@RequestParam double oldsalary,@RequestParam double newsalary){
        int count= employeeRepository.updateBySalary(oldsalary,newsalary);
        if(count>0){
            return "updated salary";
        }else{
            throw new EmployeeNotFoundException("Employee not found");
        }
    }


}
