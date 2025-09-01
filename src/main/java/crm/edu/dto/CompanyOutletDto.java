package crm.edu.dto;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;

import crm.edu.model.ProductOutlet;
import crm.edu.model.User;

import lombok.Data;

@Data
public class CompanyOutletDto {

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
   
    private Date createdAt;
    
    private int updatedBy;

    private Date updatedAt;
    

  private User userDetails;
   
 
   private ProductOutlet productCompany;
}
