package id.sales.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import id.sales.api.model.Customer;
import id.sales.api.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
  
  @Autowired
  private CustomerService service;

  @GetMapping
  public List<Customer> getAllCustomers() {
    return service.getAllCustomers();
  }

  @GetMapping("/{id}")
  public ResponseEntity<Customer> getCustomer(@PathVariable String id) {
    return service.getCustomerById(id)
      .map(ResponseEntity::ok)
      .orElse(ResponseEntity.notFound().build());
  }

}
