package com.bootcamp.demo.bc_mtr_station.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.bootcamp.demo.bc_mtr_station.entity.LineEntity;
import com.bootcamp.demo.bc_mtr_station.entity.StationEntity;
import com.bootcamp.demo.bc_mtr_station.model.MtrLine;
import com.bootcamp.demo.bc_mtr_station.model.MtrStation;
import com.bootcamp.demo.bc_mtr_station.repository.LineRepository;
import com.bootcamp.demo.bc_mtr_station.repository.StationRepository;

@Component
public class AppRunner implements CommandLineRunner {
  @Autowired
  private StationRepository stationRepository;

  @Autowired
  private LineRepository lineRepository;



  @Override
  public void run(String... args) throws Exception {
    
    
    for (MtrLine line : MtrLine.values()) {
      LineEntity lineEntity = LineEntity.builder()
          .code(line.getCode())
          .name(line.getName())
          .build();
      System.out.println(line.getCode() + "," + line.getName());
      lineRepository.save(lineEntity);
    }

    
    for (MtrStation station : MtrStation.values()) {
      StationEntity stationEntity = StationEntity.builder()
          .stationCode(station.getCode())
          .stationName(station.getName())
          .prevCode(station.getPrevCode())
          .nextCode(station.getNextCode())
          .line(lineRepository.findByCode(station.getLine().getCode()).orElseThrow())
          .build();
      stationRepository.save(stationEntity);
    }
   
  }
}