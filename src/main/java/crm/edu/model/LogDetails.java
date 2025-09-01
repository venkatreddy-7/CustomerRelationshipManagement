package crm.edu.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
public class LogDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int logDetailsId;

    private LocalDateTime inTime;
    private LocalDateTime outTime;

    @Column(precision = 9, scale = 6)
    private BigDecimal logLongitude;

    @Column(precision = 9, scale = 6)
    private BigDecimal logLatitude;
    
    

    @PrePersist
    public void onCreate() {
        this.inTime = LocalDateTime.now();
    }

   

    @PreUpdate
    public void onUpdate() {
        this.outTime = LocalDateTime.now();
    }

    @ManyToOne
    @JoinColumn(name = "user_details_user_id")
    private User user;
}
