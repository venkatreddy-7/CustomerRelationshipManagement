package crm.edu.dto;

import lombok.Data;

@Data
public class ProductPricingDTO {
    private long priceId;
    private int warrantyId;
    private int serviceId;
    private Long productCode;
}
