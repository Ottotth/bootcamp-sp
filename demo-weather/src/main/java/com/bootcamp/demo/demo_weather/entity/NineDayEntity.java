package com.bootcamp.demo.demo_weather.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "nineday_weather_record")
@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class NineDayEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "trans_time")
  private LocalDateTime transTime;

  @Column(name = "forecast_date", length = 50)
  private LocalDate forecastDate;
  
  @Column(name = "max_temp", precision = 5 , scale = 2)
  private BigDecimal maxTemp;

  @Column(name = "min_temp", precision = 5 , scale = 2)
  private BigDecimal minTemp;

  @Column(name = "max_rh", precision = 5 , scale = 2)
  private BigDecimal maxRh;

  @Column(name = "min_rh", precision = 5 , scale = 2)
  private BigDecimal minRh;

  @Column(name = "weather_description", length = 1000)
  private String weatherDescription;
  
}