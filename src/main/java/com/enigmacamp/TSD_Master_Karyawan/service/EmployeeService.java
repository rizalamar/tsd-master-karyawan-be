package com.enigmacamp.TSD_Master_Karyawan.service;

import com.enigmacamp.TSD_Master_Karyawan.dto.EmployeeUpdateDTO;
import com.enigmacamp.TSD_Master_Karyawan.dto.EmployeeRequest;
import com.enigmacamp.TSD_Master_Karyawan.entity.Employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> getAllActive();
    Employee getById(Integer id);
    Employee createFromRequest(EmployeeRequest request);
    Employee updateFromRequest(Integer id, EmployeeRequest request);
    void delete(Integer id);
    boolean isIdNumberExist(Integer id);
    boolean isIdNumberExistExcluding(Integer idNumber, Integer id);
}
