package com.enigmacamp.TSD_Master_Karyawan.dto;

import lombok.Data;

import java.util.Date;

@Data
public class EmployeeUpdateDTO {
    private String name;
    private Date birthDate;
    private Integer positionId;
    private Integer idNumber;
    private Integer gender;
}
