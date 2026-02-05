package com.bootcamp.demo.demo_database.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import com.bootcamp.demo.demo_database.entity.CustomerEntity;

public interface CustomerOperation {

  @PostMapping(value = "/customer")
  CustomerEntity createCustomer(@RequestBody CustomerEntity CustomerEntity);

  @GetMapping(value = "/customer")
  CustomerEntity getCustomerById(@RequestParam long id);

  @DeleteMapping(value = "/customer")
  void deleteCustomerById(@RequestParam long id);

  @PutMapping(value = "/customer")
  CustomerEntity updateCustomerById(@RequestParam long id,
    @RequestBody CustomerEntity CustomerEntity);

}
