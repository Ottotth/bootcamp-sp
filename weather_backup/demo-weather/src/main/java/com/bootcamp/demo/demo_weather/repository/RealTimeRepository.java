package com.bootcamp.demo.demo_weather.repository;

import java.time.LocalDateTime;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.bootcamp.demo.demo_weather.entity.RealTimeEntity;

@Repository
public interface RealTimeRepository extends JpaRepository<RealTimeEntity, LocalDateTime> {
  
}
