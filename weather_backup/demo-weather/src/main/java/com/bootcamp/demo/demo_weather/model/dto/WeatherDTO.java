package com.bootcamp.demo.demo_weather.model.dto;

import java.time.LocalDate;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;


@Getter
public class WeatherDTO {
  private String generalSituation;
  private List<WeatherForecast> weatherForecast;

  @Getter
  public static class WeatherForecast {
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyyMMdd")
    private LocalDate forecastDate;
    private String week;
    private String forecastWind;
    private String forecastWeather;
    private ForecastMaxtemp forecastMaxtemp;
    private ForecastMintemp forecastMintemp;
    private ForecastMaxrh forecastMaxrh;
    private ForecastMinrh forecastMinrh;
    private Integer forecastIcon;
    private String rSP;

    @Getter
    public static class ForecastMaxtemp {
      private Integer value;
      private String unit;
    }

    @Getter
    public static class ForecastMintemp {
      private Integer value;
      private String unit;
    }

    @Getter
    public static class ForecastMaxrh {
      private Integer value;
      private String unit;
    }

    @Getter
    public static class ForecastMinrh {
      private Integer value;
      private String unit;
    }


  }
}
