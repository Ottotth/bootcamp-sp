package com.bootcamp.demo.bc_mtr_station.dto;

import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EarliestTrainsDto {
  private LocalDateTime sysTime;
  private LocalDateTime currTime;
  private String currentStation;
  private List<Trains> trains;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
  public static class Trains {
    private String destination;
    private LocalDateTime arrivalTime;
    private String direction;
  }
}
