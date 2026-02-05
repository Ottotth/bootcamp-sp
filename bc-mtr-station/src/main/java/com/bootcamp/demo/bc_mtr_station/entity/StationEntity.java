package com.bootcamp.demo.bc_mtr_station.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "station_state", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"station_code", "line_id"})
})
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StationEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "station_code", length = 3)
  private String stationCode;

  @Column(name = "station_name", length = 100)
  private String stationName;

  @Column(name = "prev_code", length = 3)
  private String prevCode;
  
  @Column(name = "next_code", length = 3)
  private String nextCode;

  @ManyToOne
  @Setter
  @JoinColumn(name = "line_code")
  private LineEntity line;
   
}
