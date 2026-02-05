package com.bootcamp.demo.bc_mtr_station.mapper;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;
import com.bootcamp.demo.bc_mtr_station.dto.EarliestTrainsDto;
import com.bootcamp.demo.bc_mtr_station.dto.LineSingalDto;
import com.bootcamp.demo.bc_mtr_station.model.dto.MtrDTO;

@Component
public class DtoMapper {
  
  private static class TrainWithDirection {
    private final MtrDTO.StationData.TrainInfo train;
    private final String direction;
    
    public TrainWithDirection(MtrDTO.StationData.TrainInfo train, String direction) {
      this.train = train;
      this.direction = direction;
    }
    
    public MtrDTO.StationData.TrainInfo getTrain() {
      return train;
    }
    
    public String getDirection() {
      return direction;
    }
  }
  
  public EarliestTrainsDto toEarliestTrainsDto(List<MtrDTO> mtrDtos) {
    if (mtrDtos == null || mtrDtos.isEmpty()) {
      return null;
    }
    
    // 從列表中收集所有 StationData
    List<MtrDTO.StationData> allStationData = mtrDtos.stream()
        .flatMap(dto -> dto.getData().values().stream())
        .collect(Collectors.toList());
    
    if (allStationData.isEmpty()) {
      return null;
    }
    
    
    // 合併所有 StationData 的所有 UP 和 DOWN 列車，並保留方向
    List<TrainWithDirection> allTrainsWithDirection = new ArrayList<>();
    for (MtrDTO.StationData stationData : allStationData) {
      if (stationData.getUp() != null) {
        for (MtrDTO.StationData.TrainInfo train : stationData.getUp()) {
          allTrainsWithDirection.add(new TrainWithDirection(train, "UP"));
        }
      }
      if (stationData.getDown() != null) {
        for (MtrDTO.StationData.TrainInfo train : stationData.getDown()) {
          allTrainsWithDirection.add(new TrainWithDirection(train, "DOWN"));
        }
      }
    }
    
    // 按目的地分組並取得最早的列車（保留方向）
    Map<String, TrainWithDirection> earliestByDestination = allTrainsWithDirection.stream()
        .collect(Collectors.groupingBy(
            twd -> twd.getTrain().getDest(),
            Collectors.collectingAndThen(
                Collectors.minBy(Comparator.comparing(twd -> twd.getTrain().getTime())),
                opt -> opt.orElse(null)
            )
        ));
    
    // 轉換成 DTO
    List<EarliestTrainsDto.Trains> trains = earliestByDestination.values().stream()
        .filter(twd -> twd != null)
        .map(twd -> EarliestTrainsDto.Trains.builder()
            .destination(twd.getTrain().getDest())
            .arrivalTime(twd.getTrain().getTime())
            .direction(twd.getDirection())
            .build())
        .sorted(Comparator.comparing(EarliestTrainsDto.Trains::getArrivalTime))
        .collect(Collectors.toList());
    
    return EarliestTrainsDto.builder()
        .sysTime(mtrDtos.get(0).getSysTime())
        .currTime(mtrDtos.get(0).getCurrTime())
        .trains(trains)
        .build();
  }

  public LineSingalDto toLineSignalDto(List<MtrDTO> mtrDtos) {
    if (mtrDtos == null || mtrDtos.isEmpty()) {
      return null;
    }

    String[] delayStations = mtrDtos.stream()
        .filter(dto -> "Y".equalsIgnoreCase(dto.getIsDelay()))
        .flatMap(dto -> dto.getData().keySet().stream())
        .distinct()
        .toArray(String[]::new);

    String signal = null;
     if(delayStations.length == 1) {
       signal = "YELLOW";
     } else if (delayStations.length > 1) {
       signal = "RED";
     } else {
       signal = "GREEN";
     }

    for(int i =0; i< mtrDtos.size(); i++) {
      if(mtrDtos.get(i).getData() == null || mtrDtos.get(i).getData().isEmpty()) {
        mtrDtos.remove(i);
        i--;
      }
    }
    return LineSingalDto.builder()
        .sysTime(mtrDtos.get(0).getSysTime())
        .currTime(mtrDtos.get(0).getCurrTime())
        .signal(signal)
        .delayStation(delayStations)
        .build();
  }
}
