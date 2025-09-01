package crm.edu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import crm.edu.dto.CustomerPurchaseDTO;
import crm.edu.service.CustomerPurchaseService;

@CrossOrigin("*")
@RestController
public class CustomerPurchaseController {

    @Autowired
    private CustomerPurchaseService purchaseService;

    @PostMapping("/createpurchase")
    public ResponseEntity<String> createPurchase(@RequestBody CustomerPurchaseDTO dto) {
        CustomerPurchaseDTO createdPurchase = purchaseService.createPurchase(dto);
        return new ResponseEntity<>("Purchase created successfully with code: " + createdPurchase.getPurchaseCode(), HttpStatus.CREATED);
    }

    @GetMapping("/fetchallpurchase")
    public ResponseEntity<List<CustomerPurchaseDTO>> getAllPurchases() {
        List<CustomerPurchaseDTO> purchases = purchaseService.getAllPurchases();
        return new ResponseEntity<>(purchases, HttpStatus.OK);
    }

    @GetMapping("/fetchOnepurchase/{purchaseCode}")
    public ResponseEntity<CustomerPurchaseDTO> getPurchaseByCode(@PathVariable String purchaseCode) {
        CustomerPurchaseDTO dto = purchaseService.getPurchaseById(purchaseCode);
        if (dto == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(dto, HttpStatus.OK);
    }
//
//    @PutMapping("/update/{purchaseCode}")
//    public ResponseEntity<String> updatePurchase(@PathVariable String purchaseCode, @RequestBody CustomerPurchaseDTO dto) {
//        CustomerPurchaseDTO updated = purchaseService.updatePurchase(purchaseCode, dto);
//        if (updated == null) return new ResponseEntity<>("Purchase not found", HttpStatus.NOT_FOUND);
//        return new ResponseEntity<>("Purchase updated successfully", HttpStatus.OK);
//    }
//
//    @DeleteMapping("/delete/{purchaseCode}")
//    public ResponseEntity<String> deletePurchase(@PathVariable String purchaseCode) {
//        CustomerPurchaseDTO deleted = purchaseService.deletePurchase(purchaseCode);
//        if (deleted == null) return new ResponseEntity<>("Purchase not found", HttpStatus.NOT_FOUND);
//        return new ResponseEntity<>("Purchase deleted successfully", HttpStatus.OK);
//    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<CustomerPurchaseDTO>> getPurchasesByUser(@PathVariable Long userId) {
        List<CustomerPurchaseDTO> purchases = purchaseService.getPurchasesByUserId(userId);
        return new ResponseEntity<>(purchases, HttpStatus.OK);
    }
}
