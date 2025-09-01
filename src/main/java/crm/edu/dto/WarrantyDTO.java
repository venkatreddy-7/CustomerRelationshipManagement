package crm.edu.dto;
import java.math.BigDecimal;

import crm.edu.model.ProductDetails;
import crm.edu.model.ProductPricing;
import lombok.Data;

@Data
public class WarrantyDTO {

	private int warrantyId;
	private String warrantyYears;
	private double warrantyPrice;
	
	private ProductDetails details;

	private ProductPricing pricing;

}
