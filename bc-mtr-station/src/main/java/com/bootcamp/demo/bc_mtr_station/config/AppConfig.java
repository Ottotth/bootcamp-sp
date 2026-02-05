package com.bootcamp.demo.bc_mtr_station.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.web.client.RestTemplate;
import com.bootcamp.demo.bc_mtr_station.codelibrary.RedisManager;
import tools.jackson.databind.ObjectMapper;

@Configuration
public class AppConfig {
  
  @Bean
  RestTemplate restTemplate() {
    return new RestTemplate();
  }

  //Spring Boot Starter -> Bean RedisConnectionFactory
  // @Bean
  // RedisTemplate<String, String> redisTemplate(RedisConnectionFactory redisConnectionFactory) {
  //   RedisTemplate<String, String> redisTemplate = new RedisTemplate<>();
  //   redisTemplate.setConnectionFactory(redisConnectionFactory);
  //   // json <-> String
  //   redisTemplate.setKeySerializer(RedisSerializer.string());
  //   redisTemplate.setValueSerializer(RedisSerializer.json()); // object -> json -> String
  //   redisTemplate.afterPropertiesSet();
  //   // {"name" : "otto"}
  //   return redisTemplate;
  // }

  @Bean
  public RedisManager redisManager(ObjectMapper objectMapper,
      RedisConnectionFactory redisConnectionFactory) {
    return new RedisManager(objectMapper, redisConnectionFactory);
  }

  @Bean
  public ObjectMapper objectMapper() {
    return new ObjectMapper();
  }
}