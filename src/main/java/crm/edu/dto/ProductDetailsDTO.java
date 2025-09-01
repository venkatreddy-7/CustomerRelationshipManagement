package crm.edu.dto;

import java.util.Date;
import java.util.List;

import crm.edu.model.User;
import crm.edu.model.Warranty;
import lombok.Data;

@Data
public class ProductDetailsDTO {

	private long productCode;
	private String productName;
	private double productBasePrice;
	private String category;
	private String productFeatures;
	private String productDescription;
	private Date productManfacturedDate;
	private String productWarranty;
	private int productCreatedBy;
	private int totalQuantity;
	
	private Date productCreatedAt;
	private int productUpdatedBy;
	private Date productUpdatedAt;
	
	private List<Warranty> warranty; 
	private User user;
}
