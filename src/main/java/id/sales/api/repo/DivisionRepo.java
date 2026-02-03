package id.sales.api.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import id.sales.api.model.Division;

@Repository
public interface DivisionRepo extends JpaRepository<Division, String> {
  
}
