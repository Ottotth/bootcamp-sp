package com.bootcamp.demo.demo_database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.bootcamp.demo.demo_database.entity.CustomerEntity;

@Repository
public interface CustomersRepository
    extends JpaRepository<CustomerEntity, Long> {
// Hibernate (generate class implementations CustomerRepository)
// delete, insert, update (DML)
// select

}
