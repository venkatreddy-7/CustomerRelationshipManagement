	package crm.edu.model;
	
	
	import java.util.Date;
	
	import com.fasterxml.jackson.annotation.JsonBackReference;
	import com.fasterxml.jackson.annotation.JsonIgnore;
	
	import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
	import jakarta.persistence.JoinColumn;
	
	import jakarta.persistence.ManyToOne;
	import jakarta.persistence.OneToOne;
	import jakarta.persistence.PrePersist;
	import jakarta.persistence.PreUpdate;
	import jakarta.persistence.Temporal;
	import jakarta.persistence.TemporalType;
	import lombok.Data;
	
	
	
	@Data
	@Entity
	public class RegisterComplaint {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private long complaintCode;
	
	    private String complaintDescription;
	
	    private String complaintType;
	
	    @Temporal(TemporalType.DATE)
	    private Date complaintRegistrationDate;
	
	    private String complaintRegistrationStatus;
	    
	    private String status;
	
	    @Temporal(TemporalType.DATE)
	    private Date expectedResolution;
	
	    private int complaintUpdatedBy;
	    
	    private String otp;
	
	    @ManyToOne
	    @JoinColumn(name = "technicianId")
	    @JsonBackReference
	    private User userTechnician;
	
	    @ManyToOne
	    @JoinColumn(name = "adminId")
	    private User adminUser;

	
	    @ManyToOne
	    @JoinColumn(name = "customerPurchaseCode")
	    private CustomerPurchase customerPurchase;
	    
	    @OneToOne(mappedBy = "complaint")
	    @JsonIgnore
	    private History history;
	    
	    @PrePersist
		protected void onCreate() {
			Date now =new Date();
			complaintRegistrationDate =now;
			
		}
	    
	
	}