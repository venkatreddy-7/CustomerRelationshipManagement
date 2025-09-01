package crm.edu.service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import crm.edu.dto.RegisterComplaintDTO;
import crm.edu.model.CustomerPurchase;
import crm.edu.model.RegisterComplaint;
import crm.edu.model.User;
import crm.edu.repository.CustomerPurchaseRepository;
import crm.edu.repository.RegisterComplaintRepository;
import crm.edu.repository.UserRepository;

@Service
public class RegisterComplaintServiceImp implements RegisterComplaintService {

    @Autowired
    private RegisterComplaintRepository complaintRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private CustomerPurchaseRepository purchaseRepo;
    
    @Autowired
    private EmailService emailService;


    @Override
    public RegisterComplaintDTO createComplaint(RegisterComplaintDTO dto) {
        RegisterComplaint complaint = new RegisterComplaint();
        complaint.setComplaintDescription(dto.getComplaintDescription());
        complaint.setComplaintType(dto.getComplaintType());
        complaint.setComplaintRegistrationDate(dto.getComplaintRegistrationDate());
        complaint.setComplaintRegistrationStatus(dto.getComplaintRegistrationStatus());
        complaint.setStatus(dto.getStatus());
        complaint.setComplaintUpdatedBy(dto.getComplaintUpdatedBy());
        if (dto.getExpectedResolution() == null) {
            LocalDate sevenDaysLater = LocalDate.now().plusDays(7);
            
            Date expectedDate = Date.from(sevenDaysLater.atStartOfDay(ZoneId.systemDefault()).toInstant());
            complaint.setExpectedResolution(expectedDate);
            dto.setExpectedResolution(expectedDate);  
        } else {
            complaint.setExpectedResolution(dto.getExpectedResolution());
        }

        
        if (dto.getUserTechnician() != null && dto.getUserTechnician().getUserId() != 0) {
            User technician = userRepo.findById(dto.getUserTechnician().getUserId()).orElse(null);
            complaint.setUserTechnician(technician);
        }

       
        if (dto.getAdminUser() != null && dto.getAdminUser().getUserId() != 0) {
            User admin = userRepo.findById(dto.getAdminUser().getUserId()).orElse(null);
            complaint.setAdminUser(admin);
        }

       
        if (dto.getCustomerPurchase() != null 
        	    && dto.getCustomerPurchase().getPurchaseCode() != null 
        	    && !dto.getCustomerPurchase().getPurchaseCode().isEmpty()) {

        	    CustomerPurchase purchase = purchaseRepo.findById(dto.getCustomerPurchase().getPurchaseCode()).orElse(null);
        	    complaint.setCustomerPurchase(purchase);
        	}




        complaint = complaintRepo.save(complaint);

        dto.setComplaintCode(complaint.getComplaintCode());
        return dto;
    }

    @Override
    public List<RegisterComplaintDTO> getAllComplaints() {
        List<RegisterComplaint> complaints = complaintRepo.findAll();
        List<RegisterComplaintDTO> dtos = new ArrayList<>();

        for (RegisterComplaint c : complaints) {
            RegisterComplaintDTO dto = new RegisterComplaintDTO();
            dto.setComplaintCode(c.getComplaintCode());
            dto.setComplaintRegistrationDate(c.getComplaintRegistrationDate());
            dto.setComplaintDescription(c.getComplaintDescription());
            dto.setComplaintType(c.getComplaintType());
            dto.setComplaintRegistrationStatus(c.getComplaintRegistrationStatus());
            dto.setExpectedResolution(c.getExpectedResolution());
            dto.setComplaintUpdatedBy(c.getComplaintUpdatedBy());
            dto.setStatus(c.getStatus());
            dto.setUserTechnician(c.getUserTechnician());
            dto.setAdminUser(c.getAdminUser());
            dto.setCustomerPurchase(c.getCustomerPurchase());
            //System.out.println("Complaint ID: " + c.getComplaintCode() + ", status: " + c.getStatus());

            dtos.add(dto);
        }
        return dtos;
    }

    @Override
    public RegisterComplaintDTO getComplaintById(Long complaintCode) {
        RegisterComplaint complaint = complaintRepo.findById(complaintCode).orElse(null);
        if (complaint == null) return null;

        RegisterComplaintDTO dto = new RegisterComplaintDTO();
        dto.setComplaintCode(complaint.getComplaintCode());
        dto.setComplaintRegistrationDate(complaint.getComplaintRegistrationDate());
        dto.setComplaintDescription(complaint.getComplaintDescription());
        dto.setComplaintType(complaint.getComplaintType());
        dto.setComplaintRegistrationStatus(complaint.getComplaintRegistrationStatus());
        dto.setStatus(complaint.getStatus());
        dto.setExpectedResolution(complaint.getExpectedResolution());
        dto.setComplaintUpdatedBy(complaint.getComplaintUpdatedBy());
        dto.setStatus(complaint.getStatus());
        dto.setUserTechnician(complaint.getUserTechnician());
        dto.setAdminUser(complaint.getAdminUser());
        dto.setCustomerPurchase(complaint.getCustomerPurchase());

        return dto;
    }
    
    
    private String generateOtp() {
        int otp = 100000 + (int)(Math.random() * 900000); 
        return String.valueOf(otp);
    }

    
    @Override
    public RegisterComplaintDTO updateComplaint(Long complaintCode, RegisterComplaintDTO dto, boolean notifyOnAnyAssignment) {
        RegisterComplaint existing = complaintRepo.findById(complaintCode).orElse(null);
        if (existing == null) return null;

        existing.setComplaintRegistrationStatus(dto.getComplaintRegistrationStatus());
        existing.setExpectedResolution(dto.getExpectedResolution());
        existing.setComplaintUpdatedBy(dto.getComplaintUpdatedBy());

        boolean technicianChanged = false;

        if (dto.getUserTechnician() != null && dto.getUserTechnician().getUserId() != 0) {
            User technician = userRepo.findById(dto.getUserTechnician().getUserId()).orElse(null);
            if (technician != null) {
                if (notifyOnAnyAssignment) {
                    existing.setUserTechnician(technician);
                    existing.setStatus("Assigned");
                    String otp = generateOtp();
                    existing.setOtp(otp);
                    notifyCustomerAndTechnician(existing);
                } else {
                    if (!technician.equals(existing.getUserTechnician())) {
                        existing.setUserTechnician(technician);
                        existing.setStatus("Assigned");
                        technicianChanged = true;
                    }
                }
            }
        }

        if (!notifyOnAnyAssignment && technicianChanged) {
            String otp = generateOtp();
            existing.setOtp(otp);
            notifyCustomerAndTechnician(existing);
        }
        
        if (dto.getStatus() != null && dto.getStatus().equalsIgnoreCase("Closed")) {
            if ("Resolved".equalsIgnoreCase(existing.getComplaintRegistrationStatus())) {
                existing.setStatus("Closed");
            } else {
                throw new RuntimeException("Cannot close complaint. Technician has not resolved the issue yet.");
            }
        } else if (dto.getStatus() != null) {
            existing.setStatus(dto.getStatus());
        }
        
        dto.setStatus(existing.getStatus());

        if (dto.getAdminUser() != null && dto.getAdminUser().getUserId() != 0) {
            User admin = userRepo.findById(dto.getAdminUser().getUserId()).orElse(null);
            existing.setAdminUser(admin);
        }

        if (dto.getCustomerPurchase() != null 
                && dto.getCustomerPurchase().getPurchaseCode() != null 
                && !dto.getCustomerPurchase().getPurchaseCode().isEmpty()) {
            CustomerPurchase purchase = purchaseRepo.findById(dto.getCustomerPurchase().getPurchaseCode()).orElse(null);
            existing.setCustomerPurchase(purchase);
        }

        complaintRepo.save(existing);

        dto.setOtp(existing.getOtp());

        return dto;
    }
    

    
    private void notifyCustomerAndTechnician(RegisterComplaint complaint) {
        User customer = complaint.getCustomerPurchase().getUser();

        String customerAddress = customer.getDoorNo() + ", " + customer.getStreet() + ", " +
                         customer.getCity() + ", " + customer.getState() + " - " + 
                         customer.getPincode();

        User technician = complaint.getUserTechnician();

        
        emailService.sendOtpToCustomer(
            customer.getEmailId(),
            customer.getUserName(),
            complaint.getOtp(),
            technician.getUserName(),
            technician.getMobileNo()
        );

        
        emailService.sendComplaintDetailsToTechnician(
            technician.getEmailId(),
            technician.getUserName(),
            complaint.getComplaintCode(),
            complaint.getComplaintType(),
            complaint.getComplaintDescription(),
            customer.getUserName(),
            customer.getMobileNo(),
            customerAddress
        );
    }

    @Override
    public List<RegisterComplaintDTO> getComplaintsByTechnicianId(Long technicianId) {
        List<RegisterComplaint> complaints = complaintRepo.findByUserTechnician_UserId(technicianId);
        return complaints.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private RegisterComplaintDTO convertToDTO(RegisterComplaint complaint) {
        RegisterComplaintDTO dto = new RegisterComplaintDTO();
        dto.setComplaintCode(complaint.getComplaintCode());
        dto.setComplaintDescription(complaint.getComplaintDescription());
        dto.setComplaintType(complaint.getComplaintType());
        dto.setComplaintRegistrationDate(complaint.getComplaintRegistrationDate());
        dto.setComplaintRegistrationStatus(complaint.getComplaintRegistrationStatus());
        dto.setExpectedResolution(complaint.getExpectedResolution());
        dto.setComplaintUpdatedBy(complaint.getComplaintUpdatedBy());
        dto.setOtp(complaint.getOtp());
        dto.setUserTechnician(complaint.getUserTechnician());
        dto.setAdminUser(complaint.getAdminUser());
        dto.setCustomerPurchase(complaint.getCustomerPurchase());
        dto.setHistory(complaint.getHistory());
        return dto;
    }

    @Override
    public boolean verifyOtpAndResolve(Long complaintCode, String otp) {
        RegisterComplaint complaint = complaintRepo.findById(complaintCode).orElse(null);
        if (complaint == null || complaint.getOtp() == null) return false;

        if (complaint.getOtp().equals(otp)) {
            complaint.setComplaintRegistrationStatus("Resolved");
            LocalDate today = LocalDate.now();
            Date todayDate = Date.from(today.atStartOfDay(ZoneId.systemDefault()).toInstant());
            complaint.setExpectedResolution(todayDate);
            complaintRepo.save(complaint);
            return true;
        }
        return false;
    }

    
    @Override
    public List<RegisterComplaintDTO> getComplaintsByUser(Long userId) {
        List<RegisterComplaint> complaints = complaintRepo.findByCustomerPurchaseUserUserId(userId);
        return complaints.stream()
            .map(this::convertToDto) 
            .collect(Collectors.toList());
    }
    private RegisterComplaintDTO convertToDto(RegisterComplaint complaint) {
        RegisterComplaintDTO dto = new RegisterComplaintDTO();

        dto.setComplaintCode(complaint.getComplaintCode());
        dto.setComplaintDescription(complaint.getComplaintDescription());
        dto.setComplaintType(complaint.getComplaintType());
        dto.setComplaintRegistrationDate(complaint.getComplaintRegistrationDate());
        dto.setComplaintRegistrationStatus(complaint.getComplaintRegistrationStatus());
        dto.setExpectedResolution(complaint.getExpectedResolution());
        dto.setComplaintUpdatedBy(complaint.getComplaintUpdatedBy());
        dto.setOtp(complaint.getOtp());
        dto.setStatus(complaint.getStatus());
        dto.setUserTechnician(complaint.getUserTechnician());
        dto.setAdminUser(complaint.getAdminUser());
        dto.setCustomerPurchase(complaint.getCustomerPurchase());
        dto.setHistory(complaint.getHistory());

        return dto;
    }



//    @Override
//    public RegisterComplaintDTO updateComplaint(Long complaintCode, RegisterComplaintDTO dto) {
//        RegisterComplaint existing = complaintRepo.findById(complaintCode).orElse(null);
//        if (existing == null) return null;
//
//        existing.setComplaintRegistrationStatus(dto.getComplaintRegistrationStatus());
//        existing.setExpectedResolution(dto.getExpectedResolution());
//        existing.setComplaintUpdatedBy(dto.getComplaintUpdatedBy());
//
//        // Update technician if provided
//        if (dto.getUserTechnician() != null && dto.getUserTechnician().getUserId() != 0) {
//            User technician = userRepo.findById(dto.getUserTechnician().getUserId()).orElse(null);
//            existing.setUserTechnician(technician);
//        }
//
//       
//        if (dto.getAdminUser() != null && dto.getAdminUser().getUserId() != 0) {
//            User admin = userRepo.findById(dto.getAdminUser().getUserId()).orElse(null);
//            existing.setAdminUser(admin);
//        }
//
//        
//        if (dto.getCustomerPurchase() != null 
//        	    && dto.getCustomerPurchase().getPurchaseCode() != null 
//        	    && !dto.getCustomerPurchase().getPurchaseCode().isEmpty()) {
//        	    
//        	    CustomerPurchase purchase = purchaseRepo.findById(dto.getCustomerPurchase().getPurchaseCode()).orElse(null);
//        	    existing.setCustomerPurchase(purchase);
//        	}
//
//        complaintRepo.save(existing);
//        return dto;
//    }

//    @Override
//    public RegisterComplaintDTO deleteComplaint(Long complaintCode) {
//        if (complaintRepo.existsById(complaintCode)) {
//        	RegisterComplaintDTO dto=new RegisterComplaintDTO();
//        	dto.set
//            complaintRepo.deleteById(complaintCode);
//        }
//		return null;
//    }
}
