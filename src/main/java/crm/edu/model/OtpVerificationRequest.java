package crm.edu.model;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Data;

@Data
public class OtpVerificationRequest {

	private String otp;

    @DateTimeFormat(pattern = "yyyy-MM-dd") 
    private Date expectedResolution;

    private Long updatedBy;
}
