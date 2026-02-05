package com.bootcamp.demo.demo_weather.sercive.impl;



import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import com.bootcamp.demo.demo_weather.dto.WeatherDto;
import com.bootcamp.demo.demo_weather.entity.WeatherEntity;
import com.bootcamp.demo.demo_weather.mapper.DtoMapper;
import com.bootcamp.demo.demo_weather.mapper.EntityMapper;
import com.bootcamp.demo.demo_weather.model.dto.RealTimeDTO;
import com.bootcamp.demo.demo_weather.model.dto.WeatherDTO;
import com.bootcamp.demo.demo_weather.repository.RealTimeRepository;
import com.bootcamp.demo.demo_weather.repository.WeatherRepository;
import com.bootcamp.demo.demo_weather.sercive.NineDaySercive;

@Service
public class NineDaySerciveimpl implements NineDaySercive {

  @Value("${external-api.hk-observatory.domain}")
  private String domain;

  @Value("${external-api.hk-observatory.weather.path-segment}")
  private String pathSegment;

  @Value("${external-api.hk-observatory.weather.path}")
  private String path;

  @Value("${external-api.hk-observatory.weather.dataset.nine-day}")
  private String nineday;

  @Value("${external-api.hk-observatory.weather.dataset.realtime}")
  private String realtime;


  @Autowired
  private RestTemplate restTemplate;

  @Autowired
  private WeatherRepository weatherRepository;

  @Autowired
  private RealTimeRepository realTimeRepository;

  @Autowired
  private EntityMapper entityMapper;

  @Autowired
  private DtoMapper dtoMapper;



  @Override
  public List<WeatherDto> getWeatherapi() {
    MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
    params.add("dataType", nineday);
    params.add("lang", "en");
    String url = UriComponentsBuilder.newInstance()
        .scheme("https")
        .host(domain)
        .pathSegment(pathSegment)
        .path(path)
        .queryParams(params)
        .build()
        .toUriString();
    WeatherDTO weatherDTO = restTemplate.getForObject(url, WeatherDTO.class);
    // Assuming WeatherDTO has a method like getWeatherForecasts() that returns List
    List<WeatherDto> weatherDtos = dtoMapper.toWeatherDto(weatherDTO);
    List<WeatherEntity> weatherE =
        weatherDtos.stream().map(dto -> entityMapper.toWeatherEntity(dto))
            .collect(Collectors.toList());
    weatherRepository.saveAll(weatherE);
    return weatherDtos;
  }

  @Override
  public String getNowTemp() {
    String url = UriComponentsBuilder.newInstance()
        .scheme("https")
        .host(domain)
        .pathSegment(pathSegment)
        .path(path)
        .queryParam("dataType", realtime)
        .queryParam("lang", "en")
        .build()
        .toUriString();
    var realtimeDTO = restTemplate.getForObject(url, RealTimeDTO.class);
    var realtimeEntity = entityMapper.toRealTimeEntity(realtimeDTO);
    realTimeRepository.save(realtimeEntity);
    return dtoMapper.toNowTemp(realtimeDTO);
  }
}
