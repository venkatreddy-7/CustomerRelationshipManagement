package crm.edu.controller;

import crm.edu.dto.ProductPricingDTO;
import crm.edu.service.ProductPricingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
public class ProductPricingController {

    @Autowired
    private ProductPricingService pricingService;

    @PostMapping("/createPricing")
    public ResponseEntity<String> create(@RequestBody ProductPricingDTO dto) {
        ProductPricingDTO saved = pricingService.create(dto);
        return new ResponseEntity<>("Pricing has been done successfully", HttpStatus.CREATED);
    }

    @GetMapping("/fetchAllPricing")
    public ResponseEntity<List<ProductPricingDTO>> getAll() {
        List<ProductPricingDTO> all = pricingService.getAll();
        return new ResponseEntity<>(all, HttpStatus.OK);
    }

    @PutMapping("/updPricing/{priceId}")
    public ResponseEntity<String> update(@PathVariable long priceId, @RequestBody ProductPricingDTO dto) {
        ProductPricingDTO updated = pricingService.update(priceId, dto);
        return new ResponseEntity<>("Price updated successfuly", HttpStatus.OK);
    }

    @DeleteMapping("/delPricing/{priceId}")
    public ResponseEntity<String> delete(@PathVariable long priceId) {
    	ProductPricingDTO del=pricingService.deletePrice(priceId);
        return new ResponseEntity<>("ProductPricing deleted successfully", HttpStatus.OK);
    }
}
