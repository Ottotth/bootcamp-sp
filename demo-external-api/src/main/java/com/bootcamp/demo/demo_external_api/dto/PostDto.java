package com.bootcamp.demo.demo_external_api.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class PostDto {
  private Long userId;
  private Long id;
  private String title;
  private String body;



  
}
