package com.bootcamp.demo.demo_restful_api.model;

import java.time.LocalDate;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@NoArgsConstructor
@Setter
public class Customer {
  private Long id;
  private String name;
  private LocalDate dob;
  private String email;
  private static Long idcounter = 0L;

  public Customer(String name, LocalDate dob, String email) {
    this.id = ++idcounter;
    this.name = name;
    this.dob = dob;
    this.email = email;
  }
}
