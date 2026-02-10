package id.sales.api.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class SalesOrderDTO {
    @JsonProperty("salesOrderType")
    private String orderTypeCode;

    @JsonProperty("salesOrganization")
    private String salesOrgCode;

    @JsonProperty("distributionChannel")
    private String distChannelCode;

    @JsonProperty("division")
    private String divisionCode;

    private String customerId;
    private String customerName;
    private List<ItemDTO> items;

    @Data
    public static class ItemDTO {
        @JsonProperty("product")
        private String productName;
        @JsonProperty("quantityUnit")
        private Integer quantity;
        private Double price;
    }
}
