package com.bootcamp.demo.demo_database.service;

import com.bootcamp.demo.demo_database.entity.CustomerEntity;

public interface CustomerService {

  CustomerEntity createCustomer(CustomerEntity CustomerEntity);

  void deleteCustomerById(long id);

  CustomerEntity getCustomerById(long id);

  CustomerEntity updateCustomerById(long id, CustomerEntity CustomerEntity);

}
