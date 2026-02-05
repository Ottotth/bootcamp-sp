package com.bootcamp.demo.bc_mtr_station.controller.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.bootcamp.demo.bc_mtr_station.controller.MtrController;
import com.bootcamp.demo.bc_mtr_station.dto.EarliestTrainsDto;
import com.bootcamp.demo.bc_mtr_station.dto.LineSingalDto;
import com.bootcamp.demo.bc_mtr_station.entity.LineEntity;
import com.bootcamp.demo.bc_mtr_station.model.MtrLine;
import com.bootcamp.demo.bc_mtr_station.model.MtrStation;
import com.bootcamp.demo.bc_mtr_station.model.dto.MtrDTO;
import com.bootcamp.demo.bc_mtr_station.service.impl.LineServiceImpl;
import com.bootcamp.demo.bc_mtr_station.service.impl.MtrServiceImpl;

@RestController
public class MtrControllerimpl implements MtrController {
  @Autowired
  private MtrServiceImpl mtrServiceImpl;

  @Autowired
  private LineServiceImpl lineServiceImpl;

  @Override
  public MtrDTO getMtrStationStatus(@RequestParam String line,
      @RequestParam String sta) {
    MtrLine lineEnum = MtrLine.of(line);
    MtrStation staEnum = MtrStation.of(sta);
    return mtrServiceImpl.getMtrStationData(lineEnum, staEnum);
  }

  @Override
  public EarliestTrainsDto getEarliestTrains(@RequestParam String sta) {
    MtrStation staEnum = MtrStation.of(sta);
    return mtrServiceImpl.getEarliestTrains(staEnum);
  }

  @Override
  public LineSingalDto getLineSignal(@RequestParam String line) {
    MtrLine lineEnum = MtrLine.of(line);
    return mtrServiceImpl.getLineSignal(lineEnum);
  }

  @Override
  public LineEntity getLineInfo(@RequestParam String line) {
    MtrLine lineEnum = MtrLine.of(line);
    return lineServiceImpl.getLineByCode(lineEnum.getCode());
  }
}
