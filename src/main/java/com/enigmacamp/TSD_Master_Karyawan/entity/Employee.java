package com.enigmacamp.TSD_Master_Karyawan.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table(name = "T2_EMPLOYEE")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "NAME")
    private String name;

    @Column(name = "BIRTH_DATE")
    private Date birthDate;

    @ManyToOne
    @JoinColumn(name = "POSITION_ID")
    private Position position;

    @Column(name = "ID_NUMBER")
    private Integer idNumber;

    @Column(name = "GENDER")
    private Integer gender;

    @Column(name = "IS_DELETE")
    private Integer isDelete;
}
