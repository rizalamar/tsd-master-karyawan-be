package com.enigmacamp.TSD_Master_Karyawan.repository;

import com.enigmacamp.TSD_Master_Karyawan.entity.Position;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PositionRepository extends JpaRepository<Position, Integer> {
    @Query("SELECT p FROM Position p WHERE p.isDelete = 0")
    List<Position> findAllActive();
}
