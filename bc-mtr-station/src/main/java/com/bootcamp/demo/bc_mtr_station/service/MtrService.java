package com.bootcamp.demo.bc_mtr_station.service;

import com.bootcamp.demo.bc_mtr_station.dto.EarliestTrainsDto;
import com.bootcamp.demo.bc_mtr_station.dto.LineSingalDto;
import com.bootcamp.demo.bc_mtr_station.model.MtrLine;
import com.bootcamp.demo.bc_mtr_station.model.MtrStation;
import com.bootcamp.demo.bc_mtr_station.model.dto.MtrDTO;

public interface MtrService {

MtrDTO getMtrStationData(MtrLine lineCode, MtrStation stationCode);

EarliestTrainsDto getEarliestTrains(MtrStation stationCode);

LineSingalDto getLineSignal(MtrLine lineCode);
  
}
