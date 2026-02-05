package com.bootcamp.demo.demo_weather.controller.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.bootcamp.demo.demo_weather.controller.NineDayOperation;
import com.bootcamp.demo.demo_weather.dto.WeatherDto;
import com.bootcamp.demo.demo_weather.sercive.NineDaySercive;

@RestController
public class NineDayController implements NineDayOperation {

  @Autowired
  private NineDaySercive weatherSercive;

  @Override
  public List<WeatherDto> getWeatherInfo(@RequestParam String dataType , @RequestParam String lang) {
    dataType = "fnd";
    lang = "en";
    return weatherSercive.getWeatherapi();
  }

  @Override
  public String getNowTemp() {
    return weatherSercive.getNowTemp();
  }

}
