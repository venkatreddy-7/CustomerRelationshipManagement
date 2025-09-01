package crm.edu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import crm.edu.model.RegisterComplaint;
import crm.edu.model.User;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;
    
    private static final String FROM_EMAIL = "arjunreddy4655@gmail.com";

    
    public void sendRegistrationEmail(String toEmail, String userName, String mobileNo, String password) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(FROM_EMAIL);
        message.setTo(toEmail);
        message.setSubject("Welcome to CRM System - Registration Successful");
        message.setText("Hello " + userName + ",\n\n" +
                "Your registration is successful. Below are your login credentials:\n\n" +
                "Email ID: " + toEmail + "\n" +
                "Mobile Number: " + mobileNo + "\n" +
                "Password: " + password + "\n\n" +
                "Please log in to the system and update your password.\n\n" +
                "Regards,\nCRM Support Team");

        mailSender.send(message);
    }
    
    
    public void sendOtpToCustomer(String toEmail, String userName, String otp, String technicianName, String technicianMobile) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(FROM_EMAIL);
        message.setTo(toEmail);
        message.setSubject("OTP Verification for Your Complaint");
        message.setText("Dear " + userName + ",\n\n" +
        	    "We are pleased to inform you that a technician has been assigned to address your complaint.\n\n" +
        	    "Technician Details:\n" +
        	    "Name: " + technicianName + "\n" +
        	    "Mobile: " + technicianMobile + "\n\n" +
        	    "To verify your complaint, please use the One-Time Password (OTP) provided below:\n" +
        	    "OTP: " + otp + "\n\n" +
        	    "Kindly share this OTP with the technician during the visit for complaint verification.\n\n" +
        	    "Thank you for choosing our service.\n\n" +
        	    "Best regards,\n" +
        	    "CRM Support Team");

        mailSender.send(message);
    }
	
    public void sendComplaintDetailsToTechnician(
    	    String technicianEmail,
    	    String technicianName,
    	    long complaintCode,
    	    String complaintType,
    	    String complaintDescription,
    	    String customerName,
    	    String customerMobile,
    	    String customerAddress
    	) {
    	    String text = "Hello " + technicianName + ",\n\n" +
    	                  "You have been assigned a new complaint.\n\n" +
    	                  "Complaint ID: " + complaintCode + "\n" +
    	                  "Complaint Type: " + complaintType + "\n" +
    	                  "Description: " + complaintDescription + "\n\n" +
    	                  "Customer Details:\n" +
    	                  "Name: " + customerName + "\n" +
    	                  "Mobile No: " + customerMobile + "\n" +
    	                  "Address: " + customerAddress + "\n\n" +
    	                  "Please take necessary action.\n\n" +
    	                  "Regards,\nCRM Support Team";

    	    SimpleMailMessage message = new SimpleMailMessage();
    	    message.setTo(technicianEmail);
    	    message.setSubject("New Complaint Assigned");
    	    message.setText(text);
    	    message.setFrom(FROM_EMAIL);

    	    mailSender.send(message);
    	}

}

