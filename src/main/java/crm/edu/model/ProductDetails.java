package crm.edu.model;
	

import java.util.Date;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
	import jakarta.persistence.JoinColumn;
	import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
	import jakarta.persistence.PreUpdate;
	import jakarta.persistence.Temporal;
	import jakarta.persistence.TemporalType;
	import lombok.Data;
	
	@Data
	@Entity
	public class ProductDetails {
	
		@Id	
		private long productCode;
		private String productName;
		
		private double productBasePrice;

		private String category;
		private String productFeatures;
		private String productDescription;
		private Date productManfacturedDate;
		private String productWarranty;
		private int productCreatedBy;
	
		@Temporal(TemporalType.TIMESTAMP)
		private Date productCreatedAt;
		private int productUpdatedBy;
		@Temporal(TemporalType.TIMESTAMP)
		private Date productUpdatedAt;
		
		private int totalQuantity;
		
		@OneToMany(mappedBy="details")
		@JsonIgnore
		private List<Warranty> warranty;

		@ManyToOne
		@JoinColumn(name="adminUserId")
		private User user;
		
		@OneToOne(mappedBy = "details")
		@JsonIgnore
		private ProductPricing pricing;
		
		@OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
		@JsonIgnore
		private List<ProductOutlet> productAvail;

		
		
		
		@PrePersist
		protected void onCreate() {
			Date now =new Date();
			productCreatedAt=now;
			//productUpdatedAt=now;
			
		}
		
		@PreUpdate
		protected void onUpdate() {
			productUpdatedAt=new Date();
		}
		
		
	}
