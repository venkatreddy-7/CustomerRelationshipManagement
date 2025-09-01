package crm.edu.model;


import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class ServiceLocation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int serviceId;

	private double atClientLocation;
	private double atServiceLocation;

	
	@OneToOne(mappedBy = "service")
	@JsonIgnore
	private ProductPricing pricing;
}
