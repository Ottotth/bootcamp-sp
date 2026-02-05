package com.bootcamp.demo.demo_external_api.mapper;

import org.springframework.stereotype.Component;
import com.bootcamp.demo.demo_external_api.entity.CommentDTOEntity;
import com.bootcamp.demo.demo_external_api.entity.PostDTOEntity;
import com.bootcamp.demo.demo_external_api.entity.UserDTOEntity;
import com.bootcamp.demo.demo_external_api.model.dto.CommentsDTO;
import com.bootcamp.demo.demo_external_api.model.dto.PostDTO;
import com.bootcamp.demo.demo_external_api.model.dto.UserDTO;

// Something -> Entity
@Component
public class EntityMapper {

  public UserDTOEntity mapUserDTOEntity(UserDTO user) {
    return UserDTOEntity.builder().name(user.getName())
        .username(user.getUsername()).email(user.getEmail())
        .address(user.getAddress().toString()).phone(user.getPhone())
        .website(user.getWebsite()).company(user.getCompanyDto().toString())
        .build();
  }

  public PostDTOEntity mapPostEntity(PostDTO postDTO) {
    return PostDTOEntity.builder()
          .userId(postDTO.getUserId())
          .title(postDTO.getTitle())
          .body(postDTO.getBody())
          .build();
  }

  public CommentDTOEntity mapCommentEntity(CommentsDTO commentsDTO) {
    return CommentDTOEntity.builder()
    .postId(commentsDTO.getPostId())
    .name(commentsDTO.getName())
    .email(commentsDTO.getEmail())
    .body(commentsDTO.getBody())
    .build();
  }
}
