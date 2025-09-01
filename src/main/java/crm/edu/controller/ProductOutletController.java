package crm.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import crm.edu.dto.ProductOutletDTO;
import crm.edu.model.ProductOutlet;
import crm.edu.service.ProductOutletService;

import java.util.List;

@CrossOrigin("*")
@RestController
public class ProductOutletController {

    @Autowired
    private ProductOutletService outletService;

    @PostMapping("/createProOut")
    public ResponseEntity<String> create(@RequestBody ProductOutletDTO outlet) {
        ProductOutlet created = outletService.createProductOutlet(outlet);
        return new ResponseEntity<>("Data posted successFully", HttpStatus.OK);
    }

    @GetMapping("/fetchAllProOut")
    public ResponseEntity<List<ProductOutletDTO>> getAll() {
    	
    	List<ProductOutletDTO> lst=outletService.getAllProductOutlets();
        return new ResponseEntity<>(lst, HttpStatus.OK);
    }

//    @GetMapping("/fetchProduct/{productCode}")
//    public ResponseEntity<List<ProductOutlet>> getByProduct(@PathVariable String productCode) {
//    	
//    	List<ProductOutlet> lst1=outletService.getOutletsByProductCode(productCode);
//    	
//        return new ResponseEntity<>(lst1, HttpStatus.OK);
//    }
//
//    @GetMapping("/by-company/{outletId}")
//    public ResponseEntity<List<ProductOutlet>> getByCompany(@PathVariable int outletId) {
//        return ResponseEntity.ok(outletService.getOutletsByCompanyId(outletId));
//    }

    @PutMapping("/updPro/{productoutletId}")
    public ResponseEntity<ProductOutletDTO> update(@PathVariable long productoutletId, @RequestBody ProductOutletDTO outlet) {
        ProductOutletDTO updated = outletService.updateProductOutlet(productoutletId, outlet);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/delPro/{productoutletId}")
    public ResponseEntity<String> delete(@PathVariable long productoutletId) {
    	ProductOutletDTO dto= outletService.deleteProductOutlet(productoutletId);
        return new ResponseEntity<>("ProductOutlet deleted successfully", HttpStatus.OK);
    }
    
    
    @PostMapping("/assignProductQuantity")
    public ResponseEntity<String> assignProductQuantity(@RequestBody AssignProductQuantityRequest request) {
        try {
            outletService.assignProductQuantityToOutlet(
                request.getProductCode(),
                request.getOutletId(),
                request.getQuantityAssigned()
            );
            return ResponseEntity.ok("Quantity assigned successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }

    public static class AssignProductQuantityRequest {
        private long productCode;
        private int outletId;
        private int quantityAssigned;

        public long getProductCode() { return productCode; }
        public void setProductCode(long productCode) { this.productCode = productCode; }

        public int getOutletId() { return outletId; }
        public void setOutletId(int outletId) { this.outletId = outletId; }

        public int getQuantityAssigned() { return quantityAssigned; }
        public void setQuantityAssigned(int quantityAssigned) { this.quantityAssigned = quantityAssigned; }
    }

}
