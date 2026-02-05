package com.bootcamp.demo.demo_weather.dto;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WeatherDto {


  // date: 2026-09-15 sorting by date
  // max: temp
  // min: temp
  // maxRh: rh
  // minRh: rh
  // weather description

  // Store in database
  
  private LocalDate forecastDate;
  private Integer maxTemp;
  private Integer minTemp;
  private Integer maxRh;
  private Integer minRh;
  private String weatherDescription;
  
}
