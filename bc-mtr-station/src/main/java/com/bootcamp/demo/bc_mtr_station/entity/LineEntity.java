package com.bootcamp.demo.bc_mtr_station.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "line_table")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@ToString
@Setter
public class LineEntity {


  @Id
  @Column(name = "code", length = 3)
  private String code;
  
  @Column(name = "name", length = 100)
  private String name;
  
}
