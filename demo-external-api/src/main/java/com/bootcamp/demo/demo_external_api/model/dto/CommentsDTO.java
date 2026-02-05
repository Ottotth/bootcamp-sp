package com.bootcamp.demo.demo_external_api.model.dto;

import lombok.Getter;

@Getter
public class CommentsDTO {
  private Long postId;
  private Long id;
  private String name;
  private String email;
  private String body;
}
