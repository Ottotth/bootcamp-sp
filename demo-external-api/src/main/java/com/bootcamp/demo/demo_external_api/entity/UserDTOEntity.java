package com.bootcamp.demo.demo_external_api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users_dto")
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserDTOEntity {
  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Setter
  @Column(name = "Name", length = 50)
  private String name;

  @Setter
  @Column(name = "Username", length = 50)
  private String username;

  @Setter
  @Column(name = "Email", length = 100)
  private String email;

  @Setter
  @Column(name = "Address", length = 500)
  private String address;

  @Setter
  @Column(name = "Phone", length = 50)
  private String phone;

  @Setter
  @Column(name = "Website", length = 100)
  private String website;
  
  @Setter
  @Column(name = "Company", length = 500)
  private String company;

  

  
}
