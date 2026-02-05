package com.bootcamp.demo.bc_mtr_station.service.impl;

import java.time.Duration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bootcamp.demo.bc_mtr_station.codelibrary.RedisManager;
import com.bootcamp.demo.bc_mtr_station.entity.LineEntity;
import com.bootcamp.demo.bc_mtr_station.repository.LineRepository;
import com.bootcamp.demo.bc_mtr_station.service.LineService;


@Service
public class LineServiceImpl implements LineService {

  @Autowired
  private LineRepository lineRepository;


  @Autowired
  RedisManager redisManager;

  @Override
  public LineEntity save(String code, String name) {
    LineEntity lineEntity = LineEntity.builder().code(code).name(name).build();
    return lineRepository.save(lineEntity);
  }

  @Override
  public void deleteAll() {
    this.lineRepository.deleteAll();
  }

  @Override
  public LineEntity getLineByCode(String code) {
    // read redis cache
    LineEntity lineEntity = this.redisManager.get(code, LineEntity.class); // read from redis

    if (lineEntity == null) {
      // if redis cache miss, read database
      LineEntity lineEntityFromDb = this.lineRepository.findByCode(code)
          .orElseThrow(() -> new IllegalArgumentException("Data not found for code: " + code));
      this.redisManager.set(code, lineEntityFromDb, Duration.ofMinutes(30)); // write to redis
      return lineEntityFromDb;
    }
    return lineEntity;
  }
}
