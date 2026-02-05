package com.bootcamp.demo.demo_external_api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "comments")
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommentDTOEntity {

  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Id
  private Long id;

  @Setter
  @Column(name = "Post ID",length = 500)
  private Long postId;

  @Setter
  @Column(name = "Name", length = 500)
  private String name;

  @Setter
  @Column(name = "Email", length = 100)
  private String email;

  @Setter
  @Column(name = "Body", length = 2000)
  private String body;

  @Setter
  @ManyToOne
  @JoinColumn(name = "post_id_fk")
  private PostDTOEntity post;
}
