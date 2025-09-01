package crm.edu.service;

import java.util.Date;
import java.util.List;

import crm.edu.dto.RegisterComplaintDTO;

public interface RegisterComplaintService {

	RegisterComplaintDTO createComplaint(RegisterComplaintDTO dto);

	List<RegisterComplaintDTO> getAllComplaints();

	RegisterComplaintDTO getComplaintById(Long id);

	RegisterComplaintDTO updateComplaint(Long complaintCode, RegisterComplaintDTO dto, boolean notifyOnAssignment);
//
//	RegisterComplaintDTO deleteComplaint(Long complaintCode);

	List<RegisterComplaintDTO> getComplaintsByTechnicianId(Long technicianId);

	boolean verifyOtpAndResolve(Long complaintCode, String otp);

	List<RegisterComplaintDTO> getComplaintsByUser(Long userId);

//	boolean verifyOtpAndResolve(String complaintCode, String otp, Date expectedResolution, Long updatedBy);

}
