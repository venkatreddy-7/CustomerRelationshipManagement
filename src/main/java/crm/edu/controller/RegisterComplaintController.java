package crm.edu.controller;

import crm.edu.dto.RegisterComplaintDTO;
import crm.edu.service.RegisterComplaintService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin("*")
@RestController
public class RegisterComplaintController {

    @Autowired
    private RegisterComplaintService complaintService;

    @PostMapping("/createComplaint")
    public ResponseEntity<String> createComplaint(@RequestBody RegisterComplaintDTO dto) {
        
    	RegisterComplaintDTO creDto=complaintService.createComplaint(dto);
    	return new ResponseEntity<>("Complaint registered successfully",HttpStatus.CREATED);
    }

    @GetMapping("/fetchAllComplaints")
    public ResponseEntity<List<RegisterComplaintDTO>> getAllComplaints() {
    	
    	List<RegisterComplaintDTO> getDto=complaintService.getAllComplaints();
        return new ResponseEntity<>(getDto, HttpStatus.OK);
    }

    @GetMapping("/fetchOneComplaint/{complaintCode}")
    public ResponseEntity<RegisterComplaintDTO> getComplaintById(@PathVariable Long complaintCode) {
    	
    	RegisterComplaintDTO getDto=complaintService.getComplaintById(complaintCode);
        return new ResponseEntity<>(getDto, HttpStatus.OK);
        		
    }
    
    @PutMapping("/updComplaint/{complaintCode}")
    public ResponseEntity<String> updateComplaint(@PathVariable Long complaintCode, @RequestBody RegisterComplaintDTO dto,
            @RequestParam(value = "notifyOnAssignment", defaultValue = "false") boolean notifyOnAssignment) {

        RegisterComplaintDTO updDto = complaintService.updateComplaint(complaintCode, dto, notifyOnAssignment);

        if (updDto != null) {
            return new ResponseEntity<>("Complaint status has been updated successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Complaint not found", HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/technician/{userId}/complaints")
    public ResponseEntity<List<RegisterComplaintDTO>> getComplaintsForTechnician(@PathVariable Long userId) {
        List<RegisterComplaintDTO> complaints = complaintService.getComplaintsByTechnicianId(userId);
        return new ResponseEntity<>(complaints, HttpStatus.OK);
    }

    @PostMapping("/complaints/{complaintCode}/verify-otp")
    public ResponseEntity<?> verifyOtp(@PathVariable Long complaintCode, @RequestBody Map<String, String> requestBody) {

        String otp = requestBody.get("otp");
        boolean isValid = complaintService.verifyOtpAndResolve(complaintCode, otp);
        
        if (isValid) {
            return ResponseEntity.ok(Map.of("success", true));
        } else {
            return ResponseEntity.ok(Map.of("success", false));
        }
    }

    @GetMapping("/complaints/user/{userId}")
    public ResponseEntity<List<RegisterComplaintDTO>> getComplaintsByUser(@PathVariable Long userId) {
        List<RegisterComplaintDTO> complaints = complaintService.getComplaintsByUser(userId);
        return ResponseEntity.ok(complaints);
    }


//    @DeleteMapping("/deleteComplaint/{complaintCode}")
//    public ResponseEntity<String> deleteComplaint(@PathVariable Long complaintCode) {
//        complaintService.deleteComplaint(complaintCode);
//        return new ResponseEntity<>("Data has been deleted successfully", HttpStatus.OK);
//    }

}
