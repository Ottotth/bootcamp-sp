package com.bootcamp.demo.demo_external_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import com.bootcamp.demo.demo_external_api.model.dto.Cat;

//@Configuration + @Bean is for creating bean for external libraries

@Configuration
public class AppConfig {
  @Bean
  public RestTemplate restTemplate(){
    return new RestTemplate();
  }

// If there are more than 1 Bean with same type, 
// @Autowired
// private Cat cat;  --- will cause error
// then we need to use @Qualifier in Autowired
// need add @Qualifier("superCat")
  @Bean
  public Cat superCat(){
    return new Cat("peter",12);
}

 @Bean
  public Cat smallCat(){
    return new Cat("tom",2);
}




}
