package id.sales.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import id.sales.api.model.Customer;
import id.sales.api.repo.CustomerRepo;

@Service
public class CustomerService {

  @Autowired
  private CustomerRepo repo;

  public List<Customer> getAllCustomers() {
    return repo.findAll();
  }

  public Optional<Customer> getCustomerById(String id) {
    return repo.findById(id);
  }

}
