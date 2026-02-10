package id.sales.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import id.sales.api.model.DistChannel;
import id.sales.api.model.Division;
import id.sales.api.model.Product;
import id.sales.api.model.SalesOrderType;
import id.sales.api.model.SalesOrg;
import id.sales.api.service.MasterDataService;

@RestController
@RequestMapping("/api/master")
public class MasterDataController {
  
  @Autowired
  private MasterDataService service;

  @GetMapping("/order-types")
  public List<SalesOrderType> getSalesOrderTypes() {
    return service.getAllSalesOrderTypes();
  }

  @GetMapping("/sales-orgs")
  public List<SalesOrg> getSalesOrgs() {
    return service.getAllSalesOrgs();
  }

  @GetMapping("/dist-channels")
  public List<DistChannel> getDistChannels() {
    return service.getAllDistChannels();
  }

  @GetMapping("/divisions")
  public List<Division> getDivisions() {
    return service.getAllDivisions();
  }

  @GetMapping("/products")
  public List<Product> getProducts() {
    return service.getAllProducts();
  }
  
  
}
