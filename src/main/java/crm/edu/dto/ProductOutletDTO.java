package crm.edu.dto;

import crm.edu.model.CompanyOutlet;
import crm.edu.model.ProductDetails;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
public class ProductOutletDTO {

	private long productoutletId;
	
	private int productAvailbility;

	
	private ProductDetails product;
	

	private CompanyOutlet companydata;
}
