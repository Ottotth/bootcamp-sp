package com.bootcamp.demo.bc_mtr_station.service;

import org.springframework.stereotype.Repository;
import com.bootcamp.demo.bc_mtr_station.entity.StationEntity;

@Repository
public interface StationService {
  
  StationEntity save(String lineCode, String code, String description,
      String prevCode, String nextCode);
  void deleteAll();
}
