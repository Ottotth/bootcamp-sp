package com.bootcamp.demo.bc_mtr_station.service.impl;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import com.bootcamp.demo.bc_mtr_station.dto.EarliestTrainsDto;
import com.bootcamp.demo.bc_mtr_station.dto.LineSingalDto;
import com.bootcamp.demo.bc_mtr_station.entity.StationEntity;
import com.bootcamp.demo.bc_mtr_station.mapper.DtoMapper;
import com.bootcamp.demo.bc_mtr_station.model.MtrLine;
import com.bootcamp.demo.bc_mtr_station.model.MtrStation;
import com.bootcamp.demo.bc_mtr_station.model.dto.MtrDTO;
import com.bootcamp.demo.bc_mtr_station.repository.StationRepository;
import com.bootcamp.demo.bc_mtr_station.service.MtrService;
import org.springframework.beans.factory.annotation.Value;

@Service
public class MtrServiceImpl implements MtrService {

  @Autowired
  private RestTemplate restTemplate;

  @Autowired
  private DtoMapper dtoMapper;

  @Autowired
  private StationRepository stationRepository;

 

  @Value(value = "${external-api.mtr.domain}")
  private String domain;
  @Value(value = "${external-api.mtr.station.path-segment}")
  private String pathSegment;
  @Value(value = "${external-api.mtr.station.path}")
  private String path;

  @Override
  public MtrDTO getMtrStationData(MtrLine lineCode, MtrStation stationCode) {
    MultiValueMap<String, String> paramMap = new LinkedMultiValueMap<>();
    paramMap.put("line", List.of(lineCode.getCode()));
    paramMap.put("sta", List.of(stationCode.getCode()));
    String url = org.springframework.web.util.UriComponentsBuilder.newInstance() //
        .scheme("https") //
        .host(this.domain) //
        .pathSegment(this.pathSegment) //
        .path(this.path) //
        .queryParams(paramMap) //
        .build() //
        .toUriString();
    System.out.println("url=" + url);
    return this.restTemplate.getForObject(url, MtrDTO.class);
  }

  @Override
  public EarliestTrainsDto getEarliestTrains(MtrStation stationCode) {
    List<StationEntity> stationEntities = this.stationRepository.findByStationCode(stationCode.getCode());

    List<MtrDTO> stationDataList = new ArrayList<>();

    for (int i = 0; i < stationEntities.size(); i++) {
      MultiValueMap<String, String> paramMap = new LinkedMultiValueMap<>();
      paramMap.put("line", List.of(stationEntities.get(i).getLine().getCode()));
      paramMap.put("sta", List.of(stationEntities.get(i).getStationCode()));
      String url = org.springframework.web.util.UriComponentsBuilder.newInstance() //
          .scheme("https") //
          .host(this.domain) //
          .pathSegment(this.pathSegment) //
          .path(this.path) //
          .queryParams(paramMap) //
          .build() //
          .toUriString();
      MtrDTO mtrDTO = this.restTemplate.getForObject(url, MtrDTO.class);
      stationDataList.add(mtrDTO);
    }

    /* 
    MultiValueMap<String, String> paramMap = new LinkedMultiValueMap<>();
    paramMap.put("line", List.of(lineCode.getCode()));
    paramMap.put("sta", List.of(stationCode.getCode()));
    String url = org.springframework.web.util.UriComponentsBuilder.newInstance() //
        .scheme("https") //
        .host(this.domain) //
        .pathSegment(this.pathSegment) //
        .path(this.path) //
        .queryParams(paramMap) //
        .build() //
        .toUriString();
    MtrDTO mtrDTO = this.restTemplate.getForObject(url, MtrDTO.class); */
    
    EarliestTrainsDto earliestTrainsDto = dtoMapper.toEarliestTrainsDto(stationDataList);
    earliestTrainsDto.setCurrentStation(stationCode.getCode());
    return earliestTrainsDto;
  }
  @Override
  public LineSingalDto getLineSignal(MtrLine lineCode) {
    List<StationEntity> stationEntities = this.stationRepository.findByLineCode(lineCode.getCode());

    List<MtrDTO> lineDataList = new ArrayList<>();

    for (int i = 0; i < stationEntities.size(); i++) {
      MultiValueMap<String, String> paramMap = new LinkedMultiValueMap<>();
      paramMap.put("line", List.of(stationEntities.get(i).getLine().getCode()));
      paramMap.put("sta", List.of(stationEntities.get(i).getStationCode()));
      String url = org.springframework.web.util.UriComponentsBuilder.newInstance() //
          .scheme("https") //
          .host(this.domain) //
          .pathSegment(this.pathSegment) //
          .path(this.path) //
          .queryParams(paramMap) //
          .build() //
          .toUriString();
      MtrDTO mtrDTO = this.restTemplate.getForObject(url, MtrDTO.class);
      lineDataList.add(mtrDTO);
    }
    LineSingalDto lineSingalDto = dtoMapper.toLineSignalDto(lineDataList);
    lineSingalDto.setLine(lineCode.getCode());
    return lineSingalDto;
  } 
}
