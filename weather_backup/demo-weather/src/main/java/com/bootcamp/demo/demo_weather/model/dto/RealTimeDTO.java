package com.bootcamp.demo.demo_weather.model.dto;

import java.time.LocalDateTime;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;

@Getter
public class RealTimeDTO {
  private RainFall rainfall;
  private Temperature temperature;



  @Getter
  public static class RainFall {
    private List<Data> data;

      @Getter
      public static class Data {
      private String unit;
      private String place;
      private Double max;
      private boolean main;
    }
  }

  @Getter
  public static class Temperature {
    private List<Data> data;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ssXXX")
    private LocalDateTime recordTime;

    @Getter
    public static class Data {
      private String place;
      private Double value;
      private String unit;
    }

    
  }

  
}
