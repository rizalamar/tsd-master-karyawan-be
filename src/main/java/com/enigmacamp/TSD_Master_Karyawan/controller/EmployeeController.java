package com.enigmacamp.TSD_Master_Karyawan.controller;

import com.enigmacamp.TSD_Master_Karyawan.dto.EmployeeRequest;
import com.enigmacamp.TSD_Master_Karyawan.dto.EmployeeResponseDTO;
import com.enigmacamp.TSD_Master_Karyawan.entity.Employee;
import com.enigmacamp.TSD_Master_Karyawan.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<List<Employee>> getAllActive(){
        return ResponseEntity.ok(employeeService.getAllActive());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(@PathVariable Integer id){
        return ResponseEntity.ok(employeeService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Employee> create(@RequestBody EmployeeRequest request) {
        return ResponseEntity.ok(employeeService.createFromRequest(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(@PathVariable Integer id, @RequestBody EmployeeRequest request) {
        return ResponseEntity.ok(employeeService.updateFromRequest(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id){
        employeeService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/check-nip")
    public ResponseEntity<Map<String, Boolean>> checkNip(
            @RequestParam Integer idNumber,
            @RequestParam (required = false) Integer excludeId
    ){
        boolean exist;
        if(excludeId != null){
            exist = employeeService.isIdNumberExistExcluding(idNumber, excludeId);
        } else {
            exist = employeeService.isIdNumberExist(idNumber);
        }
        Map<String, Boolean> response = new HashMap<>();
        response.put("exist",exist);
        return ResponseEntity.ok(response);
    }

    // Helper Method untuk Mapping Entity ke DTO
    private EmployeeResponseDTO convertToResponseDTO(Employee employee) {
        EmployeeResponseDTO response = new EmployeeResponseDTO();
        response.setId(employee.getId());
        response.setName(employee.getName());

        // Mapping Tanggal ke String (Contoh: 27 Agustus 1998)
        if (employee.getBirthDate() != null) {
            response.setBirthDateStr(employee.getBirthDate().toString());
            // Tips: Gunakan SimpleDateFormat jika ingin format khusus Indonesia
        }

        // Mapping Nama Jabatan dari Object Position
        if (employee.getPosition() != null) {
            response.setPositionName(employee.getPosition().getName());
        } else {
            response.setPositionName("-");
        }

        response.setIdNumber(employee.getIdNumber());

        // Mapping Gender 1 -> Pria, 0 -> Wanita
        response.setGenderLabel(employee.getGender() == 1 ? "Pria" : "Wanita");

        return response;
    }
}
