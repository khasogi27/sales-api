package id.sales.api.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import id.sales.api.model.SalesOrg;

public interface SalesOrgRepo extends JpaRepository<SalesOrg, String> {
  
}
