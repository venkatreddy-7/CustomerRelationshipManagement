package crm.edu.model;


import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Data;


@Data
@Entity
public class Warranty {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int warrantyId;
	private String warrantyYears;
	
	private double warrantyPrice;

	@ManyToOne
	@JoinColumn(name="productCode")
	private ProductDetails details; 
	
	@OneToOne(mappedBy = "warranty")
	@JsonIgnore
	private ProductPricing pricing;
}
