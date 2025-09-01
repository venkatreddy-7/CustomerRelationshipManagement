package crm.edu.controller;

import crm.edu.dto.ProductDetailsDTO;
import crm.edu.model.ProductDetails;
import crm.edu.service.ProductDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
public class ProductDetailsController {

    @Autowired
    private ProductDetailsService service;

    @PostMapping("/createProduct")
    public ResponseEntity<String> create(@RequestBody ProductDetailsDTO dto) {
        ProductDetails created = service.createProduct(dto);
        return new ResponseEntity<>("Product details is successfuly added", HttpStatus.CREATED); 
    }

    @GetMapping("/fetchAllProducts")
    public ResponseEntity<List<ProductDetailsDTO>> getAll() {
        List<ProductDetailsDTO> products = service.getAllProducts();
        return new ResponseEntity<>(products, HttpStatus.OK); 
    }

    @GetMapping("fetchOneProduct/{productCode}")
    public ResponseEntity<ProductDetailsDTO> getById(@PathVariable Long productCode) {
        ProductDetailsDTO product = service.getProductDetailsId(productCode);
        
        return new ResponseEntity<>(product,HttpStatus.OK); 
    }

    @PutMapping("updateProduct/{productCode}")
    public ResponseEntity<ProductDetailsDTO> update(@PathVariable Long productCode, @RequestBody ProductDetailsDTO dto) {
        
            ProductDetailsDTO updated = service.updateProduct(productCode, dto);
            return new ResponseEntity<>(updated, HttpStatus.OK); 
        
    }
    @DeleteMapping("deleteProduct/{productCode}")
    public ResponseEntity<String> delete(@PathVariable Long productCode) {
        ProductDetails deleteProduct = service.deleteProductDetails(productCode);
        if (deleteProduct == null) {
            return new ResponseEntity<>("Product not found with code: " + productCode, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>("Data has been deleted successfully", HttpStatus.OK);
    }

}
