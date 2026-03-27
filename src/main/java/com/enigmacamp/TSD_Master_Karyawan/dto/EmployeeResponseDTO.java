package com.enigmacamp.TSD_Master_Karyawan.dto;

import lombok.Data;

@Data
public class EmployeeResponseDTO {
    private Integer id;
    private String name;
    private String birthDateStr;
    private String positionName;
    private Integer idNumber;
    private String genderLabel;
}
