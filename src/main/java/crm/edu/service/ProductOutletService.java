package crm.edu.service;

import java.util.List;

import crm.edu.dto.ProductOutletDTO;
import crm.edu.model.ProductOutlet;
import jakarta.transaction.Transactional;

public interface ProductOutletService {

	List<ProductOutletDTO> getAllProductOutlets();

	ProductOutlet createProductOutlet(ProductOutletDTO outlet);

//	List<ProductOutlet> getOutletsByProductCode(String productCode);

	ProductOutletDTO updateProductOutlet(long productoutletId, ProductOutletDTO outlet);

	ProductOutletDTO deleteProductOutlet(long productoutletId);

	@Transactional
	void assignProductQuantityToOutlet(long productCode, int outletId, int quantityAssigned);


}
