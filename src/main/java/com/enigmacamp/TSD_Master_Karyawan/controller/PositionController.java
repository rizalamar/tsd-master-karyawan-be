package com.enigmacamp.TSD_Master_Karyawan.controller;

import com.enigmacamp.TSD_Master_Karyawan.entity.Position;
import com.enigmacamp.TSD_Master_Karyawan.service.PositionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/positions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PositionController {
    private final PositionService positionService;

    @GetMapping
    public ResponseEntity<List<Position>> getAllActive(){
        return ResponseEntity.ok(positionService.getAllActive());
    }
}
