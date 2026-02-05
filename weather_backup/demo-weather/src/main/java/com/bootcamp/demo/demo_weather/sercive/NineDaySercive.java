package com.bootcamp.demo.demo_weather.sercive;

import java.util.List;
import com.bootcamp.demo.demo_weather.dto.WeatherDto;

public interface NineDaySercive {

  List<WeatherDto> getWeatherapi();

  String getNowTemp();
}
