package com.bootcamp.demo.demo_external_api.mapper;

import com.bootcamp.demo.demo_external_api.dto.CommentDto;
import com.bootcamp.demo.demo_external_api.dto.PostDto;
import com.bootcamp.demo.demo_external_api.dto.UserDto;
import com.bootcamp.demo.demo_external_api.model.dto.CommentsDTO;
import com.bootcamp.demo.demo_external_api.model.dto.PostDTO;
import com.bootcamp.demo.demo_external_api.model.dto.UserDTO;

public class Dtomapper {
  
  public static UserDto toUserDto(UserDTO userDTO){
    return UserDto.builder()
        .id(userDTO.getId())
        .name(userDTO.getName())
        .username(userDTO.getUsername())
        .email(userDTO.getEmail())
        .build();
  }

  public static PostDto toPostDto(PostDTO postDTO){
    return PostDto.builder()
        .userId(postDTO.getUserId())
        .id(postDTO.getId())
        .title(postDTO.getTitle())
        .body(postDTO.getBody())
        .build();
  }

  public static CommentDto toCommentDto(CommentsDTO commentsDTO){
    return CommentDto.builder()
        .postId(commentsDTO.getPostId())
        .id(commentsDTO.getId())
        .name(commentsDTO.getName())
        .email(commentsDTO.getEmail())
        .body(commentsDTO.getBody())
        .build();
  }
}
