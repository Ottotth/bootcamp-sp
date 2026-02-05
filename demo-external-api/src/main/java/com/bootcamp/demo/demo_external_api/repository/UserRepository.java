package com.bootcamp.demo.demo_external_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.bootcamp.demo.demo_external_api.entity.UserDTOEntity;


// Hibernate (generate class implementations UserRepository)
// Generate a class that implements UserRepository
// delete, insert, update (DML)
// select
@Repository
public interface UserRepository extends JpaRepository<UserDTOEntity, Long> {


}
