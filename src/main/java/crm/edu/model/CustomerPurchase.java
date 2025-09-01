
package crm.edu.model;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class CustomerPurchase {

    @Id
    @Column(unique = true, nullable = false)
    private String purchaseCode;

    @Temporal(TemporalType.DATE)
    private Date purchaseDate;

  
    @ManyToOne
    @JoinColumn(name = "userId")
    private User user;


    @ManyToOne
    @JoinColumn(name = "productCodeId")
    private ProductDetails product;

    @OneToMany(mappedBy = "customerPurchase")
    @JsonIgnore
    private List<RegisterComplaint> complaints;
}