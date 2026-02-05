package com.bootcamp.demo.bc_mtr_station.dto;

import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonProperty;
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
public class LineSingalDto {
  private String line;

  private String signal;

  private String[] delayStation;

  @JsonProperty("sys_time")
  private LocalDateTime sysTime;

  @JsonProperty("curr_time")
  private LocalDateTime currTime;
}
