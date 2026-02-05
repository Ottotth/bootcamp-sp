package com.bootcamp.demo.demo_weather.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import com.bootcamp.demo.demo_weather.entity.NineDayEntity;
import com.bootcamp.demo.demo_weather.model.Lang;
import com.bootcamp.demo.demo_weather.model.dto.NineDayDTO;

public interface NineDayWeatherService {
  NineDayDTO getWeather(Lang lang);

  List<NineDayEntity> getNineDayForecast(LocalDate forecastDate);

  List<NineDayEntity> getNineDayForecastBetween(LocalDateTime startDate, LocalDateTime endDate);

  List<NineDayEntity> getHotDay(double degree);

  List<NineDayEntity> getColdDay(double degree);
}
