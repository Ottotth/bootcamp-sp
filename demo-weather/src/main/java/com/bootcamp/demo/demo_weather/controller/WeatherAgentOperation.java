package com.bootcamp.demo.demo_weather.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.bootcamp.demo.demo_weather.entity.NineDayEntity;

public interface WeatherAgentOperation {

@GetMapping(value = "/weather/agent")
public List<NineDayEntity> getWeather(@RequestParam LocalDate forecastDate); 

@GetMapping(value = "/weather/between")
public List<NineDayEntity> getWeatherBetween(@RequestParam LocalDateTime startDate, @RequestParam LocalDateTime endDate);

@GetMapping(value = "/weather/hotdays")
public List<NineDayEntity> getHotDays(@RequestParam double degree);

@GetMapping(value = "/weather/colddays")
public List<NineDayEntity> getColdDays(@RequestParam double degree);
}
