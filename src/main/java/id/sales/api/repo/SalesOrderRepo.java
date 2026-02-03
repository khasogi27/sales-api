package id.sales.api.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import id.sales.api.model.SalesOrder;

public interface SalesOrderRepo extends JpaRepository<SalesOrder, String> {
  List<SalesOrder> findByCustomerNameContainingIgnoreCase(String customerName);

  @Query("SELECT o.salesOrg.code, SUM(o.totalAmount) FROM SalesOrder o GROUP BY o.salesOrg.code")
  List<Object[]> getRevenueBySalesOrg();
}
