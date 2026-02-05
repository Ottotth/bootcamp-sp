package com.bootcamp.demo.demo_external_api.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@Setter
@ToString
public class Cat {
  private String name;
  private int age;
}
