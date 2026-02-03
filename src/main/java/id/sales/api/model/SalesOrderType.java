package id.sales.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "sales_order_type")
@Getter @Setter
public class SalesOrderType {
  @Id
  private String code; 
  private String description;
}
