package id.sales.api.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class OrderItemDTO {
  private String heigherLevelItem;
  private String product;
  private String QuantityUnit;
  private String requestedQuantity;
  private String confirmedQuantity;
  private String itemCategory;
  private String customerMaterial;
  private LocalDateTime requestDeliveryDate;
  private LocalDateTime confirmedDeliveryDate;
  private String netValue;
}
