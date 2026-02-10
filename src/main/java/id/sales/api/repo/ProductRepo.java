package id.sales.api.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import id.sales.api.model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, String> {
  
}
