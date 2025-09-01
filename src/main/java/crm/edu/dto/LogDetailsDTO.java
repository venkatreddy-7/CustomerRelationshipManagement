package crm.edu.dto;

import crm.edu.model.User;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class LogDetailsDTO {
    private int logDetailsId;
    private LocalDateTime inTime;
    private LocalDateTime outTime;
    private BigDecimal logLongitude;
    private BigDecimal logLatitude;
    private User user;
}
