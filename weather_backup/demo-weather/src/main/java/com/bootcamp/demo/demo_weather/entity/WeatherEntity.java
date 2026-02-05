package com.bootcamp.demo.demo_weather.entity;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "weather")
@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class WeatherEntity {

  @Id
  @Column(name = "Forecast Date", length = 50)
  private LocalDate forecastDate;
  
  @Column(name = "Max Temp", length = 5)
  private Integer maxTemp;

  @Column(name = "Min Temp", length = 5)
  private Integer minTemp;

  @Column(name = "Max Rh", length = 5)
  private Integer maxRh;

  @Column(name = "Min Rh", length = 5)
  private Integer minRh;

  @Column(name = "Weather Description", length = 500)
  private String weatherDescription;
  
}
