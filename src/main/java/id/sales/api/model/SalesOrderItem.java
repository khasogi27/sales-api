package id.sales.api.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "sales_order_item")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class SalesOrderItem {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String productName;
  private Integer quantity;
  private Double price;

  @ManyToOne
  @JoinColumn(name = "sales_order_id", referencedColumnName = "id")
  @JsonBackReference
  private SalesOrder salesOrder;

}
