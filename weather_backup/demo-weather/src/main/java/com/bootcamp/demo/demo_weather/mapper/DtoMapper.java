package com.bootcamp.demo.demo_weather.mapper;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;
import com.bootcamp.demo.demo_weather.dto.WeatherDto;
import com.bootcamp.demo.demo_weather.model.dto.RealTimeDTO;
import com.bootcamp.demo.demo_weather.model.dto.WeatherDTO;

@Component
public class DtoMapper {


  public List<WeatherDto> toWeatherDto(WeatherDTO weatherDTO) {
    List<WeatherDto> weatherDto = weatherDTO.getWeatherForecast().stream()
        .map(forecast -> WeatherDto.builder()
            .forecastDate(forecast.getForecastDate())
            .maxTemp(forecast.getForecastMaxtemp().getValue())
            .minTemp(forecast.getForecastMintemp().getValue())
            .maxRh(forecast.getForecastMaxrh().getValue())
            .minRh(forecast.getForecastMinrh().getValue())
            .weatherDescription(forecast.getForecastWeather()).build())
        .sorted(
            (d1, d2) -> d1.getForecastDate().compareTo(d2.getForecastDate()))
        .collect(Collectors.toList());
    return weatherDto;
  }

  public String toNowTemp(RealTimeDTO realtimeDTO) {
    return "Temperature Information: \n\n" + "Place: "
        + realtimeDTO.getTemperature().getData().get(1).getPlace() + " \n"
        + "Current temperature: "
        + realtimeDTO.getTemperature().getData().get(1).getValue() + "°C"
        + " \n" + 
        "Record time: " + realtimeDTO.getTemperature().getRecordTime()
        + "\n\nRainfall Information: \n" + "Place: "
        + realtimeDTO.getRainfall().getData().get(0).getPlace() + " \n"
        + "Max rainfall: " + realtimeDTO.getRainfall().getData().get(0).getMax()
        + "mm" + " \n";
  }
}
