package crm.edu.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import crm.edu.dto.ProductPricingDTO;
import crm.edu.model.ProductPricing;
import crm.edu.repository.ProductDetailsRepository;
import crm.edu.repository.ProductPricingRepository;
import crm.edu.repository.ServiceLocationRepository;
import crm.edu.repository.WarrantyRepository;

@Service
public class ProductPricingServiceImp implements ProductPricingService {

    @Autowired
    private ProductPricingRepository pricingRepo;

    @Autowired
    private WarrantyRepository warrantyRepo;

    @Autowired
    private ServiceLocationRepository serviceRepo;

    @Autowired
    private ProductDetailsRepository detailsRepo;

  
    @Override
    public ProductPricingDTO create(ProductPricingDTO dto) {
        ProductPricing pricing = new ProductPricing();

        pricing.setWarranty(
            warrantyRepo.findById(dto.getWarrantyId())
                .orElseThrow(() -> new RuntimeException("Warranty not found with id " + dto.getWarrantyId()))
        );

        pricing.setService(
            serviceRepo.findById(dto.getServiceId())
                .orElseThrow(() -> new RuntimeException("Service Location not found with id " + dto.getServiceId()))
        );

        pricing.setDetails(
            detailsRepo.findById(dto.getProductCode())
                .orElseThrow(() -> new RuntimeException("Product Details not found with code " + dto.getProductCode()))
        );

        pricing = pricingRepo.save(pricing);


        dto.setPriceId(pricing.getPriceId());
        return dto;
    }


    @Override
    public List<ProductPricingDTO> getAll() {
        List<ProductPricing> pricingList = pricingRepo.findAll();
        List<ProductPricingDTO> dtoList = new ArrayList<>();

        for (ProductPricing pricing : pricingList) {
            ProductPricingDTO dto = new ProductPricingDTO();
            dto.setPriceId(pricing.getPriceId());
            dto.setWarrantyId((int) pricing.getWarranty().getWarrantyId());
            dto.setServiceId((int) pricing.getService().getServiceId());
            dto.setProductCode(pricing.getDetails().getProductCode());

            dtoList.add(dto);
        }
        return dtoList;
    }

    @Override
    public ProductPricingDTO update(long priceId, ProductPricingDTO dto) {
        ProductPricing pricing = pricingRepo.findById(priceId)
                .orElseThrow(() -> new RuntimeException("ProductPricing not found with id " + priceId));

        pricing.setWarranty(
            warrantyRepo.findById(dto.getWarrantyId())
                .orElseThrow(() -> new RuntimeException("Warranty not found with id " + dto.getWarrantyId()))
        );

        pricing.setService(
            serviceRepo.findById(dto.getServiceId())
                .orElseThrow(() -> new RuntimeException("Service Location not found with id " + dto.getServiceId()))
        );

        pricing.setDetails(
            detailsRepo.findById(dto.getProductCode())
                .orElseThrow(() -> new RuntimeException("Product Details not found with code " + dto.getProductCode()))
        );

        pricingRepo.save(pricing);

        dto.setPriceId(priceId);
        return dto;
    }

    @Override
    public ProductPricingDTO deletePrice(long priceId) {
        ProductPricing pricing = pricingRepo.findById(priceId)
                .orElseThrow(() -> new RuntimeException("ProductPricing not found with id " + priceId));
        
        pricingRepo.delete(pricing);

        ProductPricingDTO dto = new ProductPricingDTO();
        dto.setPriceId(priceId);
        return dto;
    }
}
