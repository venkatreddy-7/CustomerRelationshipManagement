package crm.edu.repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import crm.edu.model.RegisterComplaint;


@Repository
public interface RegisterComplaintRepository extends JpaRepository<RegisterComplaint, Long>{


	List<RegisterComplaint> findByUserTechnician_UserId(Long technicianId);
//
//	Optional<RegisterComplaint> findByComplaintCode(String complaintCode);

	List<RegisterComplaint> findByCustomerPurchaseUserUserId(Long userId);

}
