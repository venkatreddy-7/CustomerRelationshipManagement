package crm.edu.controller;

import crm.edu.dto.ServiceLocationDTO;
import crm.edu.service.ServiceLocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
public class ServiceLocationController {

    @Autowired
    private ServiceLocationService locationService;

    @PostMapping("/createService")
    public ResponseEntity<String> create(@RequestBody ServiceLocationDTO dto) {
        ServiceLocationDTO cre=locationService.createService(dto);
        return new ResponseEntity<>("Service Location created successfully", HttpStatus.CREATED);
    }

    @GetMapping("/fetchAllService")
    public ResponseEntity<List<ServiceLocationDTO>> getAll() {
        List<ServiceLocationDTO> list = locationService.getAllServiceLocations();
        return new ResponseEntity<>(list,HttpStatus.OK);
        		
    }
    
    @GetMapping("/fetchServiceId/{serviceId}")
    public ResponseEntity<ServiceLocationDTO> getByServiceLocationId(@PathVariable int serviceId){
    	ServiceLocationDTO getDto=locationService.getByServiceLocationId(serviceId);
    	return new ResponseEntity<>(getDto, HttpStatus.OK);
    			
    }

    @PutMapping("/updateService/{serviceId}")
    public ResponseEntity<String> update(@PathVariable int serviceId, @RequestBody ServiceLocationDTO dto) {
    	ServiceLocationDTO updated = locationService.updateService(serviceId, dto);
        return new ResponseEntity<>("Serive Location is Updated", HttpStatus.OK);
    }

    @DeleteMapping("/deleteService/{serviceId}")
    public ResponseEntity<String> delete(@PathVariable int serviceId) {
    	ServiceLocationDTO del=  locationService.deleteService(serviceId);
        return new ResponseEntity<>("Service Location deleted successfully", HttpStatus.OK);
    }
}
