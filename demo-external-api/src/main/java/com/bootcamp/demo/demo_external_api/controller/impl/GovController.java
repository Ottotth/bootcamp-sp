package com.bootcamp.demo.demo_external_api.controller.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import com.bootcamp.demo.demo_external_api.controller.GovOperation;
import com.bootcamp.demo.demo_external_api.dto.UserDto;
import com.bootcamp.demo.demo_external_api.mapper.Dtomapper;
import com.bootcamp.demo.demo_external_api.model.dto.CommentsDTO;
import com.bootcamp.demo.demo_external_api.model.dto.PostDTO;
import com.bootcamp.demo.demo_external_api.service.JsonPlaceHolderService;

// Use client name as controller name

@RestController
public class GovController implements GovOperation {
//Dependency Injection
  @Autowired (required = false)
  private JsonPlaceHolderService jsonPlaceHolderService;

  @Override
  public List<UserDto> getJPHUsers() {
    return jsonPlaceHolderService.getUsers().stream()
        .map(user -> Dtomapper.toUserDto(user)).collect(Collectors.toList());
  }

  @Override
  public List<PostDTO> getJPHPosts() {
    return jsonPlaceHolderService.getPosts();
  }

  @Override
  public List<CommentsDTO> getJPHComments() {
    return jsonPlaceHolderService.getComments();
  }

  @Override
  public String getCatInfo() {
    return jsonPlaceHolderService.getCat().toString(); 
  }
}

