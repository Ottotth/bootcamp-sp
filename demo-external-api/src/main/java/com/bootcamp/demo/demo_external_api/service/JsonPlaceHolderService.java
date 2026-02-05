package com.bootcamp.demo.demo_external_api.service;

import java.util.List;
import com.bootcamp.demo.demo_external_api.model.dto.Cat;
import com.bootcamp.demo.demo_external_api.model.dto.CommentsDTO;
import com.bootcamp.demo.demo_external_api.model.dto.PostDTO;
import com.bootcamp.demo.demo_external_api.model.dto.UserDTO;

public interface JsonPlaceHolderService {

  List<UserDTO> getUsers();

  List<PostDTO> getPosts();

  List<CommentsDTO> getComments();

  Cat getCat();
  
}
