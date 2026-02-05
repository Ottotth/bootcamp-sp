package com.bootcamp.demo.demo_restful_api.controller;


import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ResponseBody;
import com.bootcamp.demo.demo_restful_api.model.Customer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.bootcamp.demo.demo_restful_api.model.Database;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;



// RESTFUL API Controller
// 1. ADD - Postmapping
// 2. GET - Getmapping
// 3. DELETE - Deletemapping
// 4. PUT - Refresh/Replace the whole resource by id
// 5. PATCH - Update
@ResponseBody
@Controller
public class CustomerController {

  @PostMapping(value = "/customer")
  public String addCustomer(@RequestBody Customer c) {

    Database.customers.add(c);
    return c.getName() + " added to the list.";
  }

  @GetMapping(value = "/customerById/{id}")
  public String getCustomerByIndex(@PathVariable Long id) {
    return Database.customers.stream().filter(c -> c.getId().equals(id))
        .findAny().map(Customer::toString).orElse("Customer not found");
  }

  @GetMapping(value = "/customer")
  public Customer getMethodName(@RequestParam Long id) {
    return Database.customers.stream().filter(c -> c.getId().equals(id))
        .findAny().orElse(null);
  }


  @GetMapping(value = "/customers")
  public List<Customer> getCustomerList() {
    return Database.customers;
  }

  @DeleteMapping(value = "/customer")
  public boolean deleteCustomerByIndex(@RequestParam Long id) {
    Customer removedCustomer = Database.customers.stream()
        .filter(c -> c.getId().equals(id)).findAny().orElse(null);
    if (removedCustomer != null) {
      Database.customers.remove(removedCustomer);
    }
    return removedCustomer != null;
  }

  @PutMapping(value = "/customer/{id}")
  public Customer updateById(@PathVariable Long id,
      @RequestBody Customer customer) {
    if (!id.equals(customer.getId())) {
      return null;
    }
    Optional<Customer> customerOptional =
        Database.customers.stream().filter(c -> c.getId().equals(id)).findAny();
    if (customerOptional.isPresent()) {
      Database.customers.remove(customerOptional.get());
      Database.customers.add(customer);
      return customer;
    }
    return null;
  }

  // PATCH email by id
  @PatchMapping("/customer/email/{email}")
  public Customer updateEmailById(@RequestParam Long id,
      @PathVariable String email) {
    Optional<Customer> customerOptional =
        Database.customers.stream().filter(c -> c.getId().equals(id)).findAny();
    if (customerOptional.isPresent()) {
      Customer customerToUpdate = customerOptional.get();
      customerToUpdate.setEmail(email);
      return customerToUpdate;
    }
    return null;
  }

  @PatchMapping("/customer/name/{name}")
  public Customer updateNameById(@RequestParam Long id,
      @PathVariable String name) {
    Optional<Customer> customerOptional =
        Database.customers.stream().filter(c -> c.getId().equals(id)).findAny();
    if (customerOptional.isPresent()) {
      Customer customerToUpdate = customerOptional.get();
      customerToUpdate.setName(name);
      return customerToUpdate;
  }
    return null;
  }
}


