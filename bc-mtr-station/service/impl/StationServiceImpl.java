package com.bootcamp.demo.bc_mtr_station.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bootcamp.demo.bc_mtr_station.entity.LineEntity;
import com.bootcamp.demo.bc_mtr_station.entity.StationEntity;
import com.bootcamp.demo.bc_mtr_station.repository.LineRepository;
import com.bootcamp.demo.bc_mtr_station.repository.StationRepository;
import com.bootcamp.demo.bc_mtr_station.service.StationService;

@Service
public class StationServiceImpl implements StationService {

  @Autowired
  private StationRepository stationRepository;

  @Autowired 
  private LineRepository lineRepository;

  @Override
  public StationEntity save(String lineCode, StationEntity stationEntity) {
    LineEntity lineEntity = lineRepository.findByLineCode(lineCode)
        .orElseThrow(() -> new IllegalArgumentException("Line not found"));
    StationEntity newStation = StationEntity.builder()
        .stationCode(stationEntity.getStationCode())
        .stationName(stationEntity.getStationName())
        .prevCode(stationEntity.getPrevCode())
        .nextCode(stationEntity.getNextCode())
        .line(lineEntity)
        .build();
    return stationRepository.save(newStation);
  }
  
}