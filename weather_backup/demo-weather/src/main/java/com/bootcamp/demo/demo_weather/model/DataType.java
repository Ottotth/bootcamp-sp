package com.bootcamp.demo.demo_weather.model;

import lombok.Getter;

@Getter
public enum DataType {
  
  NINE_DAY("fnd");

  private String dataType;
  
  private DataType(String dataType) {
    this.dataType = dataType;
  }

  public static DataType fromString(String datatype){
    for(DataType dt : DataType.values()){
      if(dt.dataType.equalsIgnoreCase(datatype)){
        return dt;
      }
    }
    return null;  

  }
  }
