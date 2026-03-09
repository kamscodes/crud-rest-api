package com.practice.crud.rest;

import com.practice.crud.dao.EmployeeDAO;
import com.practice.crud.entity.Employee;
import com.practice.crud.exception.EmployeeNotFoundException;
import com.practice.crud.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;

@org.springframework.web.bind.annotation.RestController
public class RestController {

    private EmployeeService employeeService;
    private JsonMapper jsonMapper;

    @Autowired
    public RestController(EmployeeService employeeService,JsonMapper jasonMapper){
        this.employeeService = employeeService;
        this.jsonMapper = jasonMapper;
    }

    @GetMapping("/test")
    public String test (){
        return "it's working proceed";
    }

    @PostMapping("/employee")
    public Employee createEmployee (@RequestBody Employee theEmployee){

        theEmployee.setId(0);
        Employee employee = employeeService.save(theEmployee);
        return employee;
    }
    @GetMapping("/employee")
    public List<Employee> Employees (){
        return employeeService.findAll();
    }

    @DeleteMapping("/employee/{id}")
    public String deleteEmployee (@PathVariable int id){
        Employee dbEmployee = employeeService.findById(id);
        employeeService.deleteById(id);
        return "Deleted " + dbEmployee;
    }

    @GetMapping("/employee/{id}")
    public Employee findEmployee (@PathVariable int id){
        Employee employee = employeeService.findById(id);
        return employee;
    }
    @PutMapping("/employee")
    public Employee updateEmployee ( @RequestBody Employee employee){
       Employee tempEmployee = employeeService.save(employee);
        return tempEmployee;
    }

    @PatchMapping("/employee/{id}")
    public Employee patchEmployee (@PathVariable int id, @RequestBody Map<String,Object> patch){

        Employee tempEmployee = employeeService.findById(id);
        Employee patchedEmployee = jsonMapper.updateValue(tempEmployee,patch);
        Employee dbEmployee = employeeService.save(patchedEmployee);
        return dbEmployee;

    }
}
