package com.bootcamp.demo.bc_mtr_station.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.bootcamp.demo.bc_mtr_station.entity.LineEntity;
import com.bootcamp.demo.bc_mtr_station.entity.StationEntity;

@Repository
public interface StationRepository extends JpaRepository<StationEntity, Long> {
  List<StationEntity> findByLine(LineEntity lineEntity);

  List<StationEntity> findByStationCode(String code);

  List<StationEntity> findByLineCode(String lineCode);

  

}
