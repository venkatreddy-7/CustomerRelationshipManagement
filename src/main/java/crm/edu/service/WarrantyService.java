package crm.edu.service;

import java.util.List;

import crm.edu.dto.WarrantyDTO;

public interface WarrantyService {

	WarrantyDTO createWarranty(WarrantyDTO dto);

	List<WarrantyDTO> getAllWarranties();

	WarrantyDTO updateWarranty(int warrantyId, WarrantyDTO dto);

	WarrantyDTO deleteWarranty(int warrantyId);

	WarrantyDTO getWarrantyDetails(int warrantyId);

}
