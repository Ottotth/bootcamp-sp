package com.bootcamp.demo.bc_mtr_station.config;
import org.springframework.stereotype.Component;

@Component
public class AppScheduler {
  
  // @Scheduled(fixedDelay = 2000L)
  // public void hello() {
  //   System.out.println("Hello!" + System.currentTimeMillis());
  // } 

  // @Scheduled(cron = "0 30 16 ? * THU")
  // public void hhh() {
  //   System.out.println("HHH!" + System.currentTimeMillis());
  // }



  //  every seconds
  //  second, minute, hour, day of month, month, day(s) of week
  //  first Friday etc. 
  //  no Year field

  // fixDelay -> Count 2 seconds after the last completion time
  // fixRate -> if actual schedule time is delayed, it will try to catch up
}
