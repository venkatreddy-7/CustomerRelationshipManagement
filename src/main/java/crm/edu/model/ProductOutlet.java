package crm.edu.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;


@Data
@Entity
public class ProductOutlet {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long productoutletId;
	
	private int productAvailbility;	

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "outletId")
	@JsonIgnoreProperties({"productCompany", "userDetails"}) 
	private CompanyOutlet companydata;  

	@ManyToOne
	@JoinColumn(name = "productCode")
	private ProductDetails product;     


}
