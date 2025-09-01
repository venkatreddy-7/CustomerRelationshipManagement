package crm.edu.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;


@Data
@Entity
public class ProductPricing {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long priceId;
	
	@OneToOne
	@JoinColumn(name="warrantyId")
	private Warranty warranty;
	
	@OneToOne
	@JoinColumn(name = "serviceId")
	private ServiceLocation service;
	
	@OneToOne
	@JoinColumn(name = "productCode")
	private ProductDetails details;
	
}
