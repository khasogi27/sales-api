package id.sales.api.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import id.sales.api.dto.SalesOrderDTO;
import id.sales.api.model.Customer;
import id.sales.api.model.Division;
import id.sales.api.model.OrderStatus;
import id.sales.api.model.SalesOrder;
import id.sales.api.model.SalesOrderItem;
import id.sales.api.model.SalesOrderType;
import id.sales.api.model.SalesOrg;
import id.sales.api.repo.CustomerRepo;
import id.sales.api.repo.DivisionRepo;
import id.sales.api.repo.SalesOrderRepo;
import id.sales.api.repo.SalesOrderTypeRepo;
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

  @Autowired
  private DivisionRepo divisionRepo;

  @Autowired
  private SalesOrderTypeRepo salesOrderTypeRepo;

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

  @Transactional
  public SalesOrder saveOrderFromDto(SalesOrderDTO dto) {
    if (dto.getSalesOrgCode() == null || dto.getSalesOrgCode().trim().isEmpty()) {
      throw new RuntimeException("Error: Sales Organization Code is missing in request!");
    }

    SalesOrder order = new SalesOrder();
    
    SalesOrg salesOrg = salesOrgRepo.findById(dto.getSalesOrgCode())
        .orElseThrow(() -> new RuntimeException("Sales Org not found"));
    
    Customer customer = customerRepo.findById(dto.getCustomerId())
        .orElseThrow(() -> new RuntimeException("Customer not found"));

    Division division = divisionRepo.findById(dto.getDivisionCode())
        .orElseThrow(() -> new RuntimeException("Division not found"));

    SalesOrderType orderType = salesOrderTypeRepo.findById(dto.getOrderTypeCode())
        .orElseThrow(() -> new RuntimeException("Order Type not found"));

    order.setId(UUID.randomUUID().toString());
    order.setSalesOrg(salesOrg);
    order.setCustomer(customer);
    order.setCustomerName(dto.getCustomerName());
    order.setDivision(division);
    order.setSalesOrderType(orderType);
    order.setDistributionChannel(dto.getDistChannelCode());
    order.setOrderDate(LocalDate.now());

    List<SalesOrderItem> items = dto.getItems().stream().map(itemDto -> {
      SalesOrderItem item = new SalesOrderItem();
      item.setProductName(itemDto.getProductName());
      item.setQuantity(itemDto.getQuantity());
      item.setPrice(itemDto.getPrice());
      item.setSalesOrder(order);
      return item;
    }).collect(Collectors.toList());

    order.setItems(items);

    return this.saveOrder(order);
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

  public Optional<SalesOrder> getOrderById(String id) {
    return repo.findById(id);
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
