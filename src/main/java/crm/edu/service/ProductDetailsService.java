package crm.edu.service;

import java.util.List;

import crm.edu.dto.ProductDetailsDTO;
import crm.edu.model.ProductDetails;

public interface ProductDetailsService {

	ProductDetails createProduct(ProductDetailsDTO dto);

	List<ProductDetailsDTO> getAllProducts();

	ProductDetailsDTO getProductDetailsId(Long productCode);

	ProductDetailsDTO updateProduct(Long productCode, ProductDetailsDTO dto);

	ProductDetails deleteProductDetails(Long productCode);


}
