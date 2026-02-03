package id.sales.api.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import id.sales.api.model.Customer;
import id.sales.api.model.OrderStatus;
import id.sales.api.model.SalesOrder;
import id.sales.api.model.SalesOrderItem;
import id.sales.api.repo.CustomerRepo;
import id.sales.api.repo.SalesOrderRepo;
import id.sales.api.repo.SalesOrgRepo;
import jakarta.transaction.Transactional;

@Service
public class SalesOrderService {

  @Autowired
  private SalesOrderRepo repo;

  @Autowired
  private SalesOrgRepo salesOrgRepo;

  @Autowired
  private CustomerRepo customerRepo;

  public void updateMultipleStatus(List<String> ids, OrderStatus status) {
    List<SalesOrder> orders = repo.findAllById(ids);
    orders.forEach(order -> {
      order.setStatus(status);
    });
    repo.saveAll(orders);
  }

  @Transactional
  public SalesOrder saveOrder(SalesOrder order) {
    if (order.getSalesOrg() == null ||  !salesOrgRepo.existsById(order.getSalesOrg().getCode())) {
      throw new RuntimeException("Error: Sales Organization is invalid!");
    } 

    Customer existingCustomer = customerRepo.findById(order.getCustomer().getCustomerId())
      .orElseThrow(() -> new RuntimeException("Customer ID not found!"));

    order.setPaymentTerms(existingCustomer.getPaymentTerms() != null ? existingCustomer.getPaymentTerms() : "N/A");
    order.setShippingAddress(existingCustomer.getAddress() != null ? existingCustomer.getAddress() : "Address not set");

    if (order.getSalesOrganization() == null || order.getDistributionChannel() == null) {
      throw new RuntimeException("Organization Data (Sales Org & Channel) is required!");
    }
    if (order.getItems() == null || order.getItems().isEmpty()) {
      throw new RuntimeException("Items cannot be empty!");
    }


    Double total = 0.0;
    for (SalesOrderItem item : order.getItems()) {
      if (item.getQuantity() <= 0 || item.getPrice() <= 0) {
        throw new RuntimeException("Quantity or Price must be more than 0!");
      }

      item.setSalesOrder(order);
      double itemSubtotal = item.getQuantity() * item.getPrice();

      if (item.getQuantity() >= 10) itemSubtotal *= 0.9;

      total += itemSubtotal;
    }

    if (existingCustomer.getCreditLimit() > 0 && total > existingCustomer.getCreditLimit()) {
      throw new RuntimeException("Insufficient Credit Limit!");
    }

    if (total > existingCustomer.getCreditLimit()) {
      System.out.println(">>> [REJECTED] Total: " + total + " vs Limit: " + existingCustomer.getCreditLimit());
      throw new RuntimeException("Insufficient Credit Limit! Customer Limit is " + existingCustomer.getCreditLimit());
    }

    long count = repo.count() + 1;
    String year = String.valueOf(LocalDate.now().getYear());
    String formattedId = String.format("SO-%s-%04d", year, count);

    order.setId(formattedId);
    order.setCustomer(existingCustomer);
    order.setTotalAmount(total);
    order.setOrderDate(LocalDate.now());
    order.setStatus(OrderStatus.OPEN);

    return repo.save(order);
  }

  public List<SalesOrder> getAllOrders() {
    return repo.findAll();
  }

  public SalesOrder updateStatus(String id, OrderStatus status) {
    SalesOrder order = repo.findById(id)
      .orElseThrow(() -> new RuntimeException("Order ID \" + id + \" not found"));

    order.setStatus(status);
    return repo.save(order);
  }

  public List<SalesOrder> searchByCustomer(String name) {
    return repo.findByCustomerNameContainingIgnoreCase(name);
  }

  public Map<String, Double> getRevenueReport() {
    List<Object[]> results = repo.getRevenueBySalesOrg();
    return results.stream().collect(Collectors.toMap(
      result -> (String) result[0], 
      result -> (Double) result[1]
    ));
  }

  public void deleteOrder(String id) {
    if (!repo.existsById(id)) {
      throw new RuntimeException("Error: Order with ID \" + id + \" not found!");
    }
    repo.deleteById(id);
    System.out.println(">>> [SYSTEM] Order \" + id + \" has been deleted.");
  }
}
