package com.bootcamp.demo.bc_mtr_station.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.bootcamp.demo.bc_mtr_station.dto.EarliestTrainsDto;
import com.bootcamp.demo.bc_mtr_station.dto.LineSingalDto;
import com.bootcamp.demo.bc_mtr_station.entity.LineEntity;
import com.bootcamp.demo.bc_mtr_station.model.dto.MtrDTO;

public interface MtrController {

@GetMapping(value = "/station/status")
public MtrDTO getMtrStationStatus(@RequestParam String line, @RequestParam String sta);
  
@GetMapping(value = "/station/earliest")
public EarliestTrainsDto getEarliestTrains( @RequestParam String sta);

@GetMapping(value = "/line/signal")
public LineSingalDto getLineSignal(@RequestParam String line);

@GetMapping(value = "/line")
public LineEntity getLineInfo(@RequestParam String line);
}
