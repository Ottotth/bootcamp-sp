package com.bootcamp.demo.demo_weather.entity;

import java.time.LocalDateTime;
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
@Table(name = "realtime_weather_record")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RealTimeEntity {
  
  @Id
  @Column(name = "record_time", columnDefinition = "DATETIME")
  private LocalDateTime recordTime;

  @Column(name = "Temperature", length = 10)
  private Double temperature;

  @Column(name = "Rainfall", length = 10)
  private Double rainfall;


}
