package crm.edu.model;

import java.util.Date;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class CompanyOutlet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
      private int outletId;
    private String branchName;
      private String outletCity;
      private String outletState;
      private String outletPincode;
      private String outletStreet;
      private String outletCategory;
      private String outletmobile;
      
      private String companyStatus;
      
      private int createdBy;
      @Temporal(TemporalType.TIMESTAMP)
      private Date createdAt;
      
      private int updatedBy;
      @Temporal(TemporalType.TIMESTAMP)
      private Date updatedAt;
      
     @ManyToOne
    @JoinColumn(name = "userid")
    private User userDetails;
     
     @OneToMany(mappedBy = "companydata", cascade = CascadeType.ALL)
     @JsonIgnore
     private List<ProductOutlet> productCompany;


     
     @PrePersist
 	protected void onCreate() {
 		Date now =new Date();
 	 createdAt=now;
 		//userUpdatedAt=now;
 		
 	}
 	
 	@PreUpdate
 	protected void onUpdate() {
 		updatedAt=new Date();
 	}
     
}