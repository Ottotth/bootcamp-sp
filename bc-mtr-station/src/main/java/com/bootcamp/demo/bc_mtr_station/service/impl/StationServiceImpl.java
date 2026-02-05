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
  public StationEntity save(String lineCode, String code, String description,
      String prevCode, String nextCode) {
    StationEntity entity = StationEntity.builder() //
        .stationCode(code) //
        .stationName(description) //
        .nextCode(nextCode) //
        .prevCode(prevCode) //
        .build();
    System.out.println("test=" + entity);
    return this.save(lineCode, entity);
  }

  private StationEntity save(String lineCode, StationEntity stationEntity) {
    LineEntity lineEntity = this.lineRepository.findByCode(lineCode) //
        .orElseThrow(() -> new IllegalArgumentException("Line Not Found."));
    stationEntity.setLine(lineEntity);
    return this.stationRepository.save(stationEntity);
  }

  @Override
  public void deleteAll() {
    this.stationRepository.deleteAll();
  }
}