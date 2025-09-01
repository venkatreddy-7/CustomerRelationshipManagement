package crm.edu.dto;



import crm.edu.model.ProductPricing;
import lombok.Data;

@Data
public class ServiceLocationDTO {

	private int serviceId;
	
	private double atClientLocation;
	private double atServiceLocation;
	
	private ProductPricing pricing;

}
