package com.bootcamp.demo.bc_mtr_station.service;

import com.bootcamp.demo.bc_mtr_station.entity.LineEntity;

public interface LineService {
  
  LineEntity save(String code, String name);
  void deleteAll();

  LineEntity getLineByCode(String code);
}
