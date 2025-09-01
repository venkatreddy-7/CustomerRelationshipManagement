package crm.edu.service;

import java.util.List;

import crm.edu.dto.ProductPricingDTO;

public interface ProductPricingService {

	ProductPricingDTO create(ProductPricingDTO dto);

	List<ProductPricingDTO> getAll();

	ProductPricingDTO update(long priceId, ProductPricingDTO dto);



	ProductPricingDTO deletePrice(long priceId);

}
