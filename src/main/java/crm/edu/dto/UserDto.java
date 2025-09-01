package crm.edu.dto;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import crm.edu.model.ProductDetails;
import crm.edu.model.RegisterComplaint;
import crm.edu.model.Role;

import lombok.Data;


@Data
public class UserDto {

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
	
	private List<RegisterComplaint> complaints;
	private Date createdAt;
	private int updatedBy;

	private Date updatedAt;
	
	
	private Role role;
	
	private List<ProductDetails> productDetails;
	
	private List<RegisterComplaint> complaintsList;
	


}
