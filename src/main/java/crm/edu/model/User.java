
package crm.edu.model;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;
@JsonIgnoreProperties({"complaintsList"})
@Data
@Entity
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long userId;
	private String userName;
	private String mobileNo;
	private String emailId;
	private String password;
	private String doorNo;
	private String street;
	private String city;
	private String state;
	private String pincode;
	private String techStatus;
	private int createdBy;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date createdAt;
	private int updatedBy;
	@Temporal(TemporalType.TIMESTAMP)
	private Date updatedAt;
	
	@ManyToOne
	@JoinColumn(name="roleId")
	private Role role;
	
	@OneToMany(mappedBy="user", cascade = CascadeType.ALL)
	@JsonIgnore
	private List<ProductDetails> productDetails;
	
	@OneToMany(mappedBy = "user")
	@JsonIgnore
	private List<CustomerPurchase>purchases;
	
	@OneToMany(mappedBy = "userTechnician")
	@JsonManagedReference
	private List<RegisterComplaint> complaintsList;
	
	@OneToMany(mappedBy = "adminUser")
	@JsonIgnore
	private List<RegisterComplaint> complaints;
	
	
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
	@JsonIgnore
    private List<LogDetails> logDetails;
	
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
