package id.sales.api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import id.sales.api.model.DistChannel;
import id.sales.api.model.Division;
import id.sales.api.model.Product;
import id.sales.api.model.SalesOrderType;
import id.sales.api.model.SalesOrg;
import id.sales.api.repo.DistChannelRepo;
import id.sales.api.repo.DivisionRepo;
import id.sales.api.repo.ProductRepo;
import id.sales.api.repo.SalesOrderTypeRepo;
import id.sales.api.repo.SalesOrgRepo;

@Service
public class MasterDataService {

  @Autowired
  private SalesOrgRepo salesOrgRepo;

  @Autowired
  private DistChannelRepo distChannelRepo;

  @Autowired
  private SalesOrderTypeRepo salesOrderTypeRepo;

  @Autowired
  private DivisionRepo divisionRepo;

  @Autowired
  private ProductRepo productRepo;

  public List<SalesOrderType> getAllSalesOrderTypes() {
    return salesOrderTypeRepo.findAll();
  }

  public List<SalesOrg> getAllSalesOrgs() {
    return salesOrgRepo.findAll();
  }

  public List<DistChannel> getAllDistChannels() {
    return distChannelRepo.findAll();
  }

  public List<Division> getAllDivisions() {
    return divisionRepo.findAll();
  }

  public List<Product> getAllProducts() {
    return productRepo.findAll();
  }

}
