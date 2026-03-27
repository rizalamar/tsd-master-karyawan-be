package com.enigmacamp.TSD_Master_Karyawan.repository;

import com.enigmacamp.TSD_Master_Karyawan.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository <Employee, Integer> {
    @Query("SELECT e FROM Employee e WHERE e.isDelete = 0")
    List<Employee> findAllActive();

    @Query("SELECT e FROM Employee e WHERE e.idNumber = :idNumber AND e.isDelete = 0")
    Optional<Employee> findByIdNumber(@Param("idNumber") Integer idNumber);

    @Query("SELECT e FROM Employee e WHERE e.idNumber = :idNumber AND e.id != :id AND e.isDelete = 0")
    Optional<Employee> findByIdNumberExcludingId(@Param("idNumber") Integer idNumber, @Param("id") Integer id);
}
