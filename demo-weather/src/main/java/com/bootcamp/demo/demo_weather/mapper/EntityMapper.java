package com.bootcamp.demo.demo_weather.mapper;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;
import com.bootcamp.demo.demo_weather.entity.NineDayEntity;
import com.bootcamp.demo.demo_weather.model.dto.NineDayDTO.ForecastDTO;

@Component
public class EntityMapper {

  public NineDayEntity toNineDayEntity(ForecastDTO dto) {
    return NineDayEntity.builder()
        .forecastDate(dto.getForecastDate())
        .maxTemp(BigDecimal.valueOf(dto.getMaxTemp().getValue()))
        .minTemp(BigDecimal.valueOf(dto.getMinTemp().getValue()))
        .maxRh(BigDecimal.valueOf(dto.getMaxRh().getValue()))
        .minRh(BigDecimal.valueOf(dto.getMinRh().getValue()))
        .weatherDescription(dto.getDescription())
        .build();
        
  }
  
}
