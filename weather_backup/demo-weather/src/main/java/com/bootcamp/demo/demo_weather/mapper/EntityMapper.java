package com.bootcamp.demo.demo_weather.mapper;

import org.springframework.stereotype.Component;
import com.bootcamp.demo.demo_weather.dto.WeatherDto;
import com.bootcamp.demo.demo_weather.entity.RealTimeEntity;
import com.bootcamp.demo.demo_weather.entity.WeatherEntity;
import com.bootcamp.demo.demo_weather.model.dto.RealTimeDTO;

@Component
public class EntityMapper {
  
  public WeatherEntity toWeatherEntity(WeatherDto dto) {
    return WeatherEntity.builder()
        .forecastDate(dto.getForecastDate())
        .maxTemp(dto.getMaxTemp())
        .minTemp(dto.getMinTemp())
        .maxRh(dto.getMaxRh())
        .minRh(dto.getMinRh())
        .weatherDescription(dto.getWeatherDescription())
        .build();
  }

  public RealTimeEntity toRealTimeEntity(RealTimeDTO dto) {
    return RealTimeEntity.builder()
        .recordTime(dto.getTemperature().getRecordTime())
        .temperature(dto.getTemperature().getData().get(0).getValue())
        .rainfall(dto.getRainfall().getData().get(0).getMax())
        .build();
  }

}
