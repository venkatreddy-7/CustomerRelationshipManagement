package crm.edu.dto;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import crm.edu.model.CustomerPurchase;
import crm.edu.model.History;
import crm.edu.model.User;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;

@Data
public class RegisterComplaintDTO {

	private long complaintCode;

    private String complaintDescription;

    private String complaintType;

   
    private Date complaintRegistrationDate;

    private String complaintRegistrationStatus;
    
    private String status;

    
    private Date expectedResolution;

    private int complaintUpdatedBy;

    private String otp;
  
    private User userTechnician;

    private User adminUser;
    private CustomerPurchase customerPurchase;
    
    
    private History history;

}
