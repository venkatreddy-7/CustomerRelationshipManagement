package crm.edu.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import crm.edu.dto.CustomerPurchaseDTO;
import crm.edu.model.CustomerPurchase;
import crm.edu.model.ProductDetails;
import crm.edu.model.User;
import crm.edu.repository.CustomerPurchaseRepository;
import crm.edu.repository.ProductDetailsRepository;
import crm.edu.repository.UserRepository;

@Service
public class CustomerPurchaseServiceImp implements CustomerPurchaseService {

    @Autowired
    private CustomerPurchaseRepository purchaseRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductDetailsRepository productRepository;

    @Override
    public CustomerPurchaseDTO createPurchase(CustomerPurchaseDTO dto) {
        // Fetch User
        User user = userRepository.findById(dto.getUser().getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Fetch Product
        ProductDetails product = productRepository.findById(dto.getProduct().getProductCode())
                .orElseThrow(() -> new RuntimeException("Product not found"));

//        // Generate new Purchase Code
//        String newPurchaseCode = generateNextPurchaseCode();

        // Create and save new CustomerPurchase
        CustomerPurchase purchase = new CustomerPurchase();
        purchase.setPurchaseCode(dto.getPurchaseCode());
        purchase.setPurchaseDate(dto.getPurchaseDate());
        purchase.setUser(user);
        purchase.setProduct(product);

        purchaseRepository.save(purchase);

        return mapToDTO(purchase);
    }
    
//    private String generateNextPurchaseCode() {
//        Optional<CustomerPurchase> lastPurchase = purchaseRepository.findTopByOrderByPurchaseCodeDesc();
//
//        int nextNumber = 1;
//        if (lastPurchase.isPresent()) {
//            String lastCode = lastPurchase.get().getPurchaseCode(); // e.g., PC005
//            try {
//                String numericPart = lastCode.replaceAll("[^0-9]", ""); // extract numbers only
//                nextNumber = Integer.parseInt(numericPart) + 1;
//            } catch (NumberFormatException e) {
//                nextNumber = 1;
//            }
//        }
//
//        return String.format("PC%03d", nextNumber); // e.g., PC006
//    }
//


    @Override
    public List<CustomerPurchaseDTO> getAllPurchases() {
        List<CustomerPurchase> list = purchaseRepository.findAll();
        List<CustomerPurchaseDTO> dtoList = new ArrayList<>();
        for (CustomerPurchase purchase : list) {
            dtoList.add(mapToDTO(purchase));
        }
        return dtoList;
    }

    @Override
    public CustomerPurchaseDTO getPurchaseById(String purchaseCode) {
        return purchaseRepository.findById(purchaseCode).map(this::mapToDTO).orElse(null);
    }

//    @Override
//    public CustomerPurchaseDTO updatePurchase(String purchaseCode, CustomerPurchaseDTO dto) {
//        Optional<CustomerPurchase> optionalPurchase = purchaseRepository.findById(purchaseCode);
//        if (optionalPurchase.isEmpty()) return null;
//
//        CustomerPurchase purchase = optionalPurchase.get();
//
//        User user = userRepository.findById(dto.getUser().getUserId())
//                .orElseThrow(() -> new RuntimeException("User not found: " + dto.getUser().getUserId()));
//
//        ProductDetails product = productRepository.findById(dto.getProduct().getProductCode())
//                .orElseThrow(() -> new RuntimeException("Product not found: " + dto.getProduct().getProductCode()));
//
//        purchase.setPurchaseDate(dto.getPurchaseDate());
//        purchase.setUser(user);
//        purchase.setProduct(product);
//
//        purchaseRepository.save(purchase);
//        return mapToDTO(purchase);
//    }
//
//    @Override
//    public CustomerPurchaseDTO deletePurchase(String purchaseCode) {
//        Optional<CustomerPurchase> optionalPurchase = purchaseRepository.findById(purchaseCode);
//        if (optionalPurchase.isEmpty()) return null;
//
//        CustomerPurchase purchase = optionalPurchase.get();
//        purchaseRepository.deleteById(purchaseCode);
//        return mapToDTO(purchase);
//    }

    @Override
    public List<CustomerPurchaseDTO> getPurchasesByUserId(Long userId) {
        List<CustomerPurchase> purchases = purchaseRepository.findByUserUserId(userId);
        List<CustomerPurchaseDTO> dtoList = new ArrayList<>();
        for (CustomerPurchase purchase : purchases) {
            dtoList.add(mapToDTO(purchase));
        }
        return dtoList;
    }

    private CustomerPurchaseDTO mapToDTO(CustomerPurchase purchase) {
        CustomerPurchaseDTO dto = new CustomerPurchaseDTO();
        dto.setPurchaseCode(purchase.getPurchaseCode());
        dto.setPurchaseDate(purchase.getPurchaseDate());
        dto.setUser(purchase.getUser());
        dto.setProduct(purchase.getProduct());
        // You can ignore complaints or map if needed
        return dto;
    }
}
