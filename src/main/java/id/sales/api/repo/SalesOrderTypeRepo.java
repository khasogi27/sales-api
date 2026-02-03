package id.sales.api.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import id.sales.api.model.SalesOrderType;

@Repository
public interface SalesOrderTypeRepo extends JpaRepository<SalesOrderType, String> {
  
}
