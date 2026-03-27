package com.enigmacamp.TSD_Master_Karyawan.service.impl;

import com.enigmacamp.TSD_Master_Karyawan.entity.Position;
import com.enigmacamp.TSD_Master_Karyawan.repository.PositionRepository;
import com.enigmacamp.TSD_Master_Karyawan.service.PositionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PositionServiceImpl implements PositionService {
    private final PositionRepository positionRepository;

    @Override
    public List<Position> getAllActive() {
        return positionRepository.findAllActive();
    }
}
