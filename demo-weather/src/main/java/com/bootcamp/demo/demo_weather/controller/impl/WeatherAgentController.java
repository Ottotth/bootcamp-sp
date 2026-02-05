package com.bootcamp.demo.demo_weather.controller.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.bootcamp.demo.demo_weather.controller.WeatherAgentOperation;
import com.bootcamp.demo.demo_weather.entity.NineDayEntity;
import com.bootcamp.demo.demo_weather.service.NineDayWeatherService;

@RestController
public class WeatherAgentController implements WeatherAgentOperation {


  @Autowired
  private NineDayWeatherService nineDayWeatherService;

  @Override
  public List<NineDayEntity> getWeather(@RequestParam LocalDate forecastDate) {
    return nineDayWeatherService.getNineDayForecast(forecastDate);
  }

  @Override
  public List<NineDayEntity> getWeatherBetween(
      @RequestParam LocalDateTime startDate,
      @RequestParam LocalDateTime endDate) {
    return nineDayWeatherService.getNineDayForecastBetween(startDate, endDate);
  }

  @Override
  public List<NineDayEntity> getHotDays(@RequestParam double degree) {
    return nineDayWeatherService.getHotDay(degree);
  }

  @Override
  public List<NineDayEntity> getColdDays(@RequestParam double degree) {
    return nineDayWeatherService.getColdDay(degree);
  }
}
