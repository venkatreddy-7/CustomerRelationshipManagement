package crm.edu.service;

import java.util.List;

import crm.edu.dto.CustomerPurchaseDTO;
import crm.edu.model.CustomerPurchase;

public interface CustomerPurchaseService {

	CustomerPurchaseDTO createPurchase(CustomerPurchaseDTO dto);

	List<CustomerPurchaseDTO> getAllPurchases();

	CustomerPurchaseDTO getPurchaseById(String purchaseCode);

//	CustomerPurchaseDTO updatePurchase(String purchaseCode, CustomerPurchaseDTO dto);
//
//	CustomerPurchaseDTO deletePurchase(String purchaseCode);

	List<CustomerPurchaseDTO> getPurchasesByUserId(Long userId);

}
