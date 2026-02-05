package com.bootcamp.demo.demo_weather.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.bootcamp.demo.demo_weather.entity.NineDayEntity;
import java.time.LocalDate;
import java.time.LocalDateTime;


@Repository
public interface NineDayRespository extends JpaRepository<NineDayEntity, Long> {
 List<NineDayEntity> findByForecastDate(LocalDate forecastDate);
 // read the method naming -> MySQL

 List<NineDayEntity> findByTransTimeBetween(LocalDateTime startDate, LocalDateTime endDate);
  

  // JPQL (Java Persistence Query Language)
 @Query(value = "SELECT e FROM NineDayEntity e WHERE e.maxTemp >= :degree")
 List<NineDayEntity> findByHotDaysJQL(Double degree);

 // Native Query
 @Query(value = "SELECT * FROM nineday_weather_record WHERE min_temp <= :degree", nativeQuery = true)
 List<NineDayEntity> findByColdDayJQL (Double degree);

  
}
