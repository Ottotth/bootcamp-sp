package com.bootcamp.demo.demo_database.controller.impl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.bootcamp.demo.demo_database.controller.CustomerOperation;
import com.bootcamp.demo.demo_database.entity.CustomerEntity;
import com.bootcamp.demo.demo_database.service.CustomerService;

@RestController //@RestController = @Controller + @ResponseBody
public class CustomerController implements CustomerOperation{
  @Autowired
  private CustomerService customerService;

  @Override
  public CustomerEntity createCustomer(@RequestBody CustomerEntity CustomerEntity){
    return this.customerService.createCustomer(CustomerEntity);
  }

  @Override
  public CustomerEntity getCustomerById(@RequestParam long id){
    return this.customerService.getCustomerById(id);
  }

 
  @Override
  public void deleteCustomerById(@RequestParam long id){
    this.customerService.deleteCustomerById(id);
  }

  
  @Override
  public CustomerEntity updateCustomerById(@RequestParam long id,
      @RequestBody CustomerEntity CustomerEntity){
    return this.customerService.updateCustomerById(id, CustomerEntity);
      }

}
