package id.sales.api.model;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "sales_order")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class SalesOrder {
  @Id
  private String id;
  
  private LocalDate orderDate;
  private Double totalAmount;
  private String salesOrganization;
  private String distributionChannel;
  private String paymentTerms;
  private String shippingAddress;

  @OneToMany(mappedBy = "salesOrder", cascade = CascadeType.ALL)
  @JsonManagedReference
  private List<SalesOrderItem> items;

  @Enumerated(EnumType.STRING)
  private OrderStatus status;

  @ManyToOne
  @JoinColumn(name = "sales_org_code")
  private SalesOrg salesOrg;

  @ManyToOne
  @JoinColumn(name = "dist_channel_code")
  private DistChannel distChannel;

  @ManyToOne
  @JoinColumn(name = "customer_id")
  private Customer customer;

  @JoinColumn(name = "customer_name")
  private String customerName;

  @ManyToOne
  @JoinColumn(name = "division_code")
  private Division division;

  @ManyToOne
  @JoinColumn(name = "order_type_code")
  private SalesOrderType salesOrderType;

}
