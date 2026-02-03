package id.sales.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "customer")
@Getter @Setter
public class Customer {
  @Id
  private String customerId;

  private String name;
  private double creditLimit;
  private String address;
  private String email;
  private String paymentTerms;
}
