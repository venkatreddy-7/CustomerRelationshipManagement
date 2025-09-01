package crm.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import crm.edu.dto.CompanyOutletDto;
import crm.edu.service.CompanyOutletService;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
public class CompanyOutletController {

    @Autowired
    private CompanyOutletService outletService;

    @PostMapping("/createCompany")
    public ResponseEntity<CompanyOutletDto> createOutlet(@RequestBody CompanyOutletDto dto) {
    	CompanyOutletDto newDto=outletService.createOutlet(dto);
        return new ResponseEntity<>(newDto, HttpStatus.CREATED);
    }
    
    @GetMapping("/fetchOneSerSal/{outletCategory}")
    public ResponseEntity<List<CompanyOutletDto>> getOutletService(@PathVariable String outletCategory) {
        List<CompanyOutletDto> dtoService = outletService.getOutletByService(outletCategory);
        return new ResponseEntity<>(dtoService, HttpStatus.OK);
    }
    
    
    @GetMapping("/fetchOneCompany/{outletId}")
    public ResponseEntity<CompanyOutletDto> getOutletbyId(@PathVariable int outletId) {
        CompanyOutletDto dtoService = outletService.getOutletbyId(outletId);
        return new ResponseEntity<>(dtoService, HttpStatus.OK);
    }
    

    @GetMapping("/fetchAllCompany")
    public ResponseEntity<List<CompanyOutletDto>> getAllOutlets() {
    	List<CompanyOutletDto> listDto=outletService.getAllOutlets();
        return new ResponseEntity<>(listDto, HttpStatus.OK);
    }

    @PutMapping("/updCompany/{outletId}")
    public ResponseEntity<CompanyOutletDto> updateOutlet(@PathVariable int outletId, @RequestBody CompanyOutletDto dto) {
        CompanyOutletDto updated = outletService.updateOutlet(outletId, dto);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/delCompany/{outletId}")
    public ResponseEntity<String> deleteOutlet(@PathVariable int outletId) {
    	CompanyOutletDto delDto= outletService.deleteOutlet(outletId);
        return new ResponseEntity<>("Company Outlet Data has been deleted successfully", HttpStatus.OK);
    }
}
