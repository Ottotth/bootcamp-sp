package com.bootcamp.demo.bc_mtr_station.model.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MtrDTO {
  
  @JsonProperty("sys_time")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime sysTime;
  
  @JsonProperty("curr_time")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime currTime;
  
  @JsonProperty("data")
  private Map<String, StationData> data;
  
  @JsonProperty("isdelay")
  private String isDelay;
  
  @JsonProperty("status")
  private Integer status;
  
  @JsonProperty("message")
  private String message;

  @Getter
  @Setter
  @Builder
  @AllArgsConstructor
  @NoArgsConstructor
  public static class StationData {
  
    @JsonProperty("curr_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime currTime;
  
    @JsonProperty("sys_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime sysTime;
  
    @JsonProperty("DOWN")
    private List<TrainInfo> down;
  
    @JsonProperty("UP")
    private List<TrainInfo> up;

    @Getter
    @Setter
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class TrainInfo {

      private Integer seq;
      
      private String dest;

      private String plat;
    
      @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
      private LocalDateTime time;
    
      private Integer ttnt;
    
      private String valid;

      private String source;
    
    }
  }

}
