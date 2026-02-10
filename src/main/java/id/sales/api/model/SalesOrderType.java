package id.sales.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "sales_order_type")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class SalesOrderType {
  @Id
  private String code; 
  private String description;
}
