package com.bootcamp.demo.demo_restful_api.model;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter
public class Database {
  public static List<String> names = new ArrayList<>();
  
  public static List<Customer> customers = new ArrayList<>();
}
