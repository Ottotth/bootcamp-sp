package com.bootcamp.demo.demo_external_api.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import com.bootcamp.demo.demo_external_api.dto.UserDto;
import com.bootcamp.demo.demo_external_api.model.dto.CommentsDTO;
import com.bootcamp.demo.demo_external_api.model.dto.PostDTO;

// https://jsonplaceholder.typicode.com/users

public interface GovOperation{
 
  @GetMapping(value = "/gov/jph/users")
  List<UserDto> getJPHUsers();
  
  @GetMapping(value = "/cat")
  String getCatInfo();

  @GetMapping(value = "/gov/jph/posts")
  List<PostDTO> getJPHPosts();

  @GetMapping(value = "/gov/jph/comments")
  List<CommentsDTO> getJPHComments();
}
