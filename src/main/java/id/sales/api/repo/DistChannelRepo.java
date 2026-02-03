package id.sales.api.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import id.sales.api.model.DistChannel;

@Repository
public interface DistChannelRepo extends JpaRepository<DistChannel, String> {

}