package com.practice.crud.service;

import com.practice.crud.dao.EmployeeDAO;
import com.practice.crud.entity.Employee;
import com.practice.crud.exception.EmployeeNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    private EmployeeDAO employeeDao;

    public EmployeeServiceImpl (EmployeeDAO employeeDao){
        this.employeeDao = employeeDao;
    }

    @Override
    public List<Employee> findAll() {
        return employeeDao.findAll();
    }

    @Override
    public Employee findById(int id) {
        if(employeeDao.findById(id) == null){
            throw new EmployeeNotFoundException("Employee with " + id + " not found");
        }
        return employeeDao.findById(id);
    }

    @Transactional
    @Override
    public Employee save(Employee employee) {
        return employeeDao.save(employee);
    }

    @Transactional
    @Override
    public void deleteById(int id) {
        employeeDao.deleteById(id);
    }
}
