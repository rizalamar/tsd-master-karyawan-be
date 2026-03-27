package com.enigmacamp.TSD_Master_Karyawan.service.impl;

import com.enigmacamp.TSD_Master_Karyawan.dto.EmployeeRequest;
import com.enigmacamp.TSD_Master_Karyawan.dto.EmployeeUpdateDTO;
import com.enigmacamp.TSD_Master_Karyawan.entity.Employee;
import com.enigmacamp.TSD_Master_Karyawan.entity.Position;
import com.enigmacamp.TSD_Master_Karyawan.repository.EmployeeRepository;
import com.enigmacamp.TSD_Master_Karyawan.repository.PositionRepository;
import com.enigmacamp.TSD_Master_Karyawan.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final PositionRepository positionRepository;

    @Override
    public List<Employee> getAllActive() {
        return employeeRepository.findAllActive();
    }

    @Override
    public Employee getById(Integer id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    @Override
    public Employee createFromRequest(EmployeeRequest request) {
        Position position = positionRepository.findById(request.getPositionId())
                .orElseThrow(() -> new RuntimeException("Position not found"));

        Employee employee = new Employee();
        employee.setName(request.getName());
        employee.setBirthDate(request.getBirthDate());
        employee.setPosition(position);
        employee.setIdNumber(request.getIdNumber());
        employee.setGender(request.getGender());
        employee.setIsDelete(0);
        return employeeRepository.save(employee);
    }

    @Override
    public Employee updateFromRequest(Integer id, EmployeeRequest request) {
        Employee employee = getById(id);
        Position position = positionRepository.findById(request.getPositionId())
                .orElseThrow(() -> new RuntimeException("Position not found"));

        employee.setName(request.getName());
        employee.setBirthDate(request.getBirthDate());
        employee.setPosition(position);
        employee.setIdNumber(request.getIdNumber());
        employee.setGender(request.getGender());
        return employeeRepository.save(employee);
    }

    @Override
    public void delete(Integer id) {
        Employee employee = getById(id);
        employee.setIsDelete(1);
        employeeRepository.save(employee);
    }

    @Override
    public boolean isIdNumberExist(Integer id) {
        return employeeRepository.findByIdNumber(id).isPresent();
    }

    @Override
    public boolean isIdNumberExistExcluding(Integer idNumber, Integer id) {
        return employeeRepository.findByIdNumberExcludingId(idNumber, id).isPresent();
    }
}
