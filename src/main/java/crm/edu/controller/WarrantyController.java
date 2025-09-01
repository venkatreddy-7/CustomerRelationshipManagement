package crm.edu.controller;

import crm.edu.dto.WarrantyDTO;
import crm.edu.service.WarrantyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
public class WarrantyController {

    @Autowired
    private WarrantyService warrantyService;

    @PostMapping("/createWarranty")
    public ResponseEntity<String> createWarranty(@RequestBody WarrantyDTO dto) {
        WarrantyDTO created = warrantyService.createWarranty(dto);
        return new ResponseEntity<>("Warrenty details are added", HttpStatus.CREATED);
    }

    @GetMapping("/fetchAllWarranty")
    public ResponseEntity<List<WarrantyDTO>> getAllWarranties() {
        List<WarrantyDTO> all = warrantyService.getAllWarranties();
        return new ResponseEntity<>(all, HttpStatus.OK);
    }
    
    @GetMapping("/fetchWarranty/{warrantyId}")
    public ResponseEntity<WarrantyDTO> getWarrantyDetails(@PathVariable int warrantyId){
    	WarrantyDTO getDto=warrantyService.getWarrantyDetails(warrantyId);
    	return new ResponseEntity<>(getDto, HttpStatus.OK);
    }

    @PutMapping("/updateWarranty/{warrantyId}")
    public ResponseEntity<String> updateWarranty(@PathVariable int warrantyId, @RequestBody WarrantyDTO dto) {
        WarrantyDTO updated = warrantyService.updateWarranty(warrantyId, dto);
        return new ResponseEntity<>("Warranty details are updated", HttpStatus.OK);
    }

    @DeleteMapping("/deleteWarranty/{warrantyId}")
    public ResponseEntity<String> deleteWarranty(@PathVariable int warrantyId) {
    	WarrantyDTO del= warrantyService.deleteWarranty(warrantyId);
        return new ResponseEntity<>("Warranty deleted successfully", HttpStatus.OK);
    }
}
