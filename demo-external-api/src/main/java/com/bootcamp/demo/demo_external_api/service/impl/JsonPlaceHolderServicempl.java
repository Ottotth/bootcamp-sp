package com.bootcamp.demo.demo_external_api.service.impl;

import java.util.Arrays;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import com.bootcamp.demo.demo_external_api.entity.CommentDTOEntity;
import com.bootcamp.demo.demo_external_api.entity.PostDTOEntity;
import com.bootcamp.demo.demo_external_api.entity.UserDTOEntity;
import com.bootcamp.demo.demo_external_api.mapper.EntityMapper;
import com.bootcamp.demo.demo_external_api.model.dto.Cat;
import com.bootcamp.demo.demo_external_api.model.dto.CommentsDTO;
import com.bootcamp.demo.demo_external_api.model.dto.PostDTO;
import com.bootcamp.demo.demo_external_api.model.dto.UserDTO;
import com.bootcamp.demo.demo_external_api.repository.CommentRepository;
import com.bootcamp.demo.demo_external_api.repository.PostRepository;
import com.bootcamp.demo.demo_external_api.repository.UserRepository;
import com.bootcamp.demo.demo_external_api.service.JsonPlaceHolderService;

@Service // Create a bean of this class
public class JsonPlaceHolderServicempl implements JsonPlaceHolderService {
  @Autowired
  private RestTemplate restTemplate;

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private PostRepository postRepository;

  @Autowired
  private CommentRepository commentRepository;

  @Autowired
  private EntityMapper entityMapper;


  // Check application.yml for these values
  @Value("${external-api.jsonplaceholder.domain}")
  private String domainPath;
  @Value("${external-api.jsonplaceholder.uri.users}")
  private String userPath;
  @Value("${external-api.jsonplaceholder.uri.posts}")
  private String postPath;
  @Value("${external-api.jsonplaceholder.uri.comments}")
  private String commentPath;

  @Autowired
  @Qualifier("superCat")
  private Cat cat;

  // Call external API and get the data
  @Override
  public List<UserDTO> getUsers() {
    String url = UriComponentsBuilder.newInstance().
    scheme("https").
    host(this.domainPath).
    path(this.userPath).
    build().toUriString();

    UserDTO[] users = this.restTemplate.getForObject(url, UserDTO[].class);
    List<UserDTOEntity> userEntities = Arrays.stream(users)
        .map(user -> entityMapper.mapUserDTOEntity(user)).toList();
    // Store all users in the database
    userRepository.saveAll(userEntities);
    return Arrays.asList(users);
  }

  @Override
  public List<PostDTO> getPosts() {
    String url = UriComponentsBuilder.newInstance().
    scheme("https").
    host(this.domainPath).
    path(this.postPath).
    build().toUriString();

    PostDTO[] posts = this.restTemplate.getForObject(url, PostDTO[].class);
    List<PostDTOEntity> postEntities = Arrays.stream(posts).map(post -> {
      UserDTOEntity user = userRepository.findById(post.getUserId())
          .orElseThrow(() -> new IllegalArgumentException("User Id not found"));
      PostDTOEntity postEntity = entityMapper.mapPostEntity(post);
      postEntity.setUser(user);
      return postEntity;
    }).toList();
    postRepository.saveAll(postEntities);

    return Arrays.asList(posts);
  }

  @Override
  public List<CommentsDTO> getComments() {
    String url = UriComponentsBuilder.newInstance().
    scheme("https").
    host(this.domainPath).
    path(this.commentPath).
    build().toUriString();

    CommentsDTO[] comments = this.restTemplate.getForObject(url, CommentsDTO[].class);
    List<CommentDTOEntity> commentEntities = Arrays.stream(comments)
        .map(comment -> {
          PostDTOEntity post = postRepository.findById(comment.getPostId())
              .orElseThrow(() -> new IllegalArgumentException("Post Id not found"));
          CommentDTOEntity commentEntity = entityMapper.mapCommentEntity(comment);
          commentEntity.setPost(post);
          return commentEntity;
        }).toList();
    commentRepository.saveAll(commentEntities);
    return Arrays.asList(comments);
  }


  public Cat getCat() {
    return cat;
  }
}
