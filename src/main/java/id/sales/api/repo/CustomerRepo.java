package id.sales.api.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import id.sales.api.model.Customer;

public interface CustomerRepo extends JpaRepository<Customer, String> {
  
}
