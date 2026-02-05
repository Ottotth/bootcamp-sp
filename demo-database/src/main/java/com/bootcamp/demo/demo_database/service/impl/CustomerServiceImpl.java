package com.bootcamp.demo.demo_database.service.impl;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bootcamp.demo.demo_database.entity.CustomerEntity;
import com.bootcamp.demo.demo_database.repository.CustomersRepository;
import com.bootcamp.demo.demo_database.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {
  // save / save all -> insert / insert all
  // findById, findAll -> select / select all
  // deleteById, deleteAll -> delete

  @Autowired
  private CustomersRepository customersRepository;

  @Override
  public CustomerEntity createCustomer(CustomerEntity CustomerEntity){
    return customersRepository.save(CustomerEntity);
  }

  @Override
  public void deleteCustomerById(long id){
    customersRepository.deleteById(id);
  }
  
  @Override
  public CustomerEntity getCustomerById(long id){
    return customersRepository.findById(id).orElse(null);
  }
  
  @Override
  public CustomerEntity updateCustomerById(long id, CustomerEntity customerEntity){
    Optional<CustomerEntity> existingCustomer =
        this.customersRepository.findById(id);
    if(existingCustomer.isPresent()){
      CustomerEntity updateCustomer = existingCustomer.get();
      // update fields
      updateCustomer.setName(customerEntity.getName());
      updateCustomer.setEmail(customerEntity.getEmail());
      updateCustomer.setDob(customerEntity.getDob());
      return this.customersRepository.save(updateCustomer);
    }
    return null;
  }
  
  
}
