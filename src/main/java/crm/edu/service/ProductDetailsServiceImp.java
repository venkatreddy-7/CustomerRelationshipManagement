package crm.edu.service;

import crm.edu.dto.ProductDetailsDTO;
import crm.edu.model.ProductDetails;
import crm.edu.model.User;
import crm.edu.repository.ProductDetailsRepository;
import crm.edu.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductDetailsServiceImp implements ProductDetailsService {

    @Autowired
    private ProductDetailsRepository detailsRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public ProductDetails createProduct(ProductDetailsDTO dto) {
        ProductDetails product = convertToEntity(dto);
        Long userId = dto.getUser().getUserId();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        product.setUser(user);
        product.setProductCreatedBy(userId.intValue());

        return detailsRepository.save(product);
    }

    @Override
    public List<ProductDetailsDTO> getAllProducts() {
        List<ProductDetails> products = detailsRepository.findAll();
        List<ProductDetailsDTO> dtos = new ArrayList<>();

        for (ProductDetails product : products) {
            dtos.add(convertToDto(product));
        }

        return dtos;
    }

    @Override
    public ProductDetailsDTO getProductDetailsId(Long productCode) {
        ProductDetails product = detailsRepository.findById(productCode).orElse(null);
        if (product == null) return null;

        return convertToDto(product);
    }

    @Override
    public ProductDetailsDTO updateProduct(Long productCode, ProductDetailsDTO dto) {
        ProductDetails product = detailsRepository.findById(productCode).orElse(null);
        if (product == null) return null;

        product.setProductName(dto.getProductName());
        product.setProductBasePrice(dto.getProductBasePrice());
        product.setProductDescription(dto.getProductDescription());
        product.setProductFeatures(dto.getProductFeatures());
        product.setProductManfacturedDate(dto.getProductManfacturedDate());
        product.setProductWarranty(dto.getProductWarranty());
        product.setProductUpdatedAt(dto.getProductUpdatedAt());
        product.setTotalQuantity(dto.getTotalQuantity());

        if (dto.getUser() != null && dto.getUser() != null) {
            User user = userRepository.findById(dto.getUser().getUserId()).orElse(null);
            if (user != null) {
                product.setUser(user);
                Long userId=user.getUserId();
                product.setProductUpdatedBy(userId.intValue());
            }
        }

        ProductDetails updatedProduct = detailsRepository.save(product);
        return convertToDto(updatedProduct);
    }

    @Override
    public ProductDetails deleteProductDetails(Long productCode) {
        ProductDetails product = detailsRepository.findById(productCode).orElse(null);
        if (product != null) {
            detailsRepository.deleteById(productCode);
        }
        return product;
    }

    // ======= PRIVATE MAPPER METHODS =======

    private ProductDetailsDTO convertToDto(ProductDetails p) {
        ProductDetailsDTO dto = new ProductDetailsDTO();
        dto.setProductCode(p.getProductCode());
        dto.setProductName(p.getProductName());
        dto.setProductBasePrice(p.getProductBasePrice());
        dto.setProductDescription(p.getProductDescription());
        dto.setProductFeatures(p.getProductFeatures());
        dto.setCategory(p.getCategory());
        dto.setProductManfacturedDate(p.getProductManfacturedDate());
        dto.setProductWarranty(p.getProductWarranty());
        dto.setProductCreatedAt(p.getProductCreatedAt());
        dto.setProductCreatedBy(p.getProductCreatedBy());
        dto.setProductUpdatedAt(p.getProductUpdatedAt());
        dto.setProductUpdatedBy(p.getProductUpdatedBy());
        dto.setTotalQuantity(p.getTotalQuantity());

        if (p.getUser() != null) {
            User user = new User();
            user.setUserId(p.getUser().getUserId());
            dto.setUser(user);
        }

        return dto;
    }

    private ProductDetails convertToEntity(ProductDetailsDTO dto) {
        ProductDetails p = new ProductDetails();
        p.setProductCode(dto.getProductCode());
        p.setProductName(dto.getProductName());
        p.setProductBasePrice(dto.getProductBasePrice());
        p.setProductDescription(dto.getProductDescription());
        p.setCategory(dto.getCategory());
        p.setProductFeatures(dto.getProductFeatures());
        p.setProductManfacturedDate(dto.getProductManfacturedDate());
        p.setProductWarranty(dto.getProductWarranty());
        p.setProductCreatedAt(dto.getProductCreatedAt());
        p.setProductCreatedBy(dto.getProductCreatedBy());
        p.setProductUpdatedAt(dto.getProductUpdatedAt());
        p.setProductUpdatedBy(dto.getProductUpdatedBy());
        p.setTotalQuantity(dto.getTotalQuantity());
        return p;
    }

}
