package id.sales.api.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import id.sales.api.dto.SalesOrderDTO;
import id.sales.api.model.OrderStatus;
import id.sales.api.model.SalesOrder;
import id.sales.api.service.SalesOrderService;

@RestController
@RequestMapping("/api/orders")
public class SalesOrderController {
  
  @Autowired
  private SalesOrderService service;

  @GetMapping
  public List<SalesOrder> getListAllOrders() {
    return service.getAllOrders();
  }

  @GetMapping("/report/revenue")
  public Map<String, Double> getRevenueReport() {
    return service.getRevenueReport();
  }

  @GetMapping("/{id}")
  public ResponseEntity<SalesOrder> getOrder(@PathVariable String id) {
    return service.getOrderById(id)
      .map(ResponseEntity::ok)
      .orElse(ResponseEntity.notFound().build());
  }
  
  @PostMapping
  public ResponseEntity<SalesOrder> createOrder(@RequestBody SalesOrderDTO orderDto) {
    SalesOrder newOrder = service.saveOrderFromDto(orderDto);
    return ResponseEntity.ok(newOrder);
  }

  @PatchMapping("/{id}/status")
  public ResponseEntity<SalesOrder> updateStatus(@PathVariable String id, @RequestParam OrderStatus status) {
    SalesOrder updatedOrder = service.updateStatus(id, status);
    return ResponseEntity.ok(updatedOrder);
  }

  @GetMapping("/search")
  public List<SalesOrder> search(@RequestParam String name) {
    return service.searchByCustomer(name);
  }

  @PatchMapping("/batch-status")
  public ResponseEntity<String> updateBatchStatus (@RequestBody List<String> ids, @RequestParam OrderStatus status) {
    service.updateMultipleStatus(ids, status);
    return ResponseEntity.ok("Successfully updated \" + ids.size() + \" orders.");
  }

  @DeleteMapping("{id}")
  public ResponseEntity<String> deleteOrder(@PathVariable String id) {
    service.deleteOrder(id);
    return ResponseEntity.ok("Order " + id + " deteled Successfully!");
  }
  
}
