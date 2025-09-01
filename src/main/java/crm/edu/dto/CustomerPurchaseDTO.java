
package crm.edu.dto;

import java.util.Date;
import java.util.List;

import crm.edu.model.ProductDetails;
import crm.edu.model.RegisterComplaint;
import crm.edu.model.User;
import lombok.Data;

@Data
public class CustomerPurchaseDTO {
 private String purchaseCode;
 private Date purchaseDate;
 private User user;
 private ProductDetails product;
 private List<RegisterComplaint> complaints;
}
