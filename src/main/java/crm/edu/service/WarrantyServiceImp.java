package crm.edu.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import crm.edu.dto.WarrantyDTO;
import crm.edu.model.ProductDetails;
import crm.edu.model.Warranty;
import crm.edu.repository.ProductDetailsRepository;
import crm.edu.repository.WarrantyRepository;

@Service
public class WarrantyServiceImp implements WarrantyService {

    @Autowired
    private WarrantyRepository warrantyRepo;
    
    @Autowired
    private ProductDetailsRepository detailsRepository;

    @Override
    public WarrantyDTO createWarranty(WarrantyDTO dto) {
        Warranty warranty = new Warranty();
        warranty.setWarrantyYears(dto.getWarrantyYears());
        warranty.setWarrantyPrice(dto.getWarrantyPrice());
        
        ProductDetails pd= detailsRepository.findById(dto.getDetails().getProductCode()).orElse(null);
        
        
        warranty.setDetails(pd);
        warrantyRepo.save(warranty);

        WarrantyDTO newDto = new WarrantyDTO();
        newDto.setWarrantyId(warranty.getWarrantyId());
        newDto.setWarrantyYears(warranty.getWarrantyYears());
        newDto.setWarrantyPrice(warranty.getWarrantyPrice());
        newDto.setDetails(warranty.getDetails());
        return newDto;
    }

    @Override
    public List<WarrantyDTO> getAllWarranties() {
        List<Warranty> list = warrantyRepo.findAll();
        List<WarrantyDTO> dtoList = new ArrayList<>();

        for (Warranty w : list) {
            WarrantyDTO dto = new WarrantyDTO();
            dto.setWarrantyId(w.getWarrantyId());
            dto.setWarrantyYears(w.getWarrantyYears());
            dto.setWarrantyPrice(w.getWarrantyPrice());
            dto.setDetails(w.getDetails());
            dtoList.add(dto);
        }

        return dtoList;
    }

    @Override
    public WarrantyDTO updateWarranty(int warrantyId, WarrantyDTO dto) {
        Warranty warranty = warrantyRepo.findById(warrantyId).orElse(null);

        if (warranty != null) {
            warranty.setWarrantyYears(dto.getWarrantyYears());
            warranty.setWarrantyPrice(dto.getWarrantyPrice());
            ProductDetails pd=detailsRepository.findById(dto.getDetails().getProductCode()).orElse(null);
            warranty.setDetails(pd);
            warrantyRepo.save(warranty);
        }

        WarrantyDTO updatedDto = new WarrantyDTO();
        updatedDto.setWarrantyId(warranty.getWarrantyId());
        updatedDto.setWarrantyYears(warranty.getWarrantyYears());
        updatedDto.setWarrantyPrice(warranty.getWarrantyPrice());
        updatedDto.setDetails(warranty.getDetails());
       
        return updatedDto;
    }

    @Override
    public WarrantyDTO deleteWarranty(int warrantyId) {
        Warranty warranty = warrantyRepo.findById(warrantyId).orElse(null);

        WarrantyDTO delDto = new WarrantyDTO();
        delDto.setWarrantyId(warranty.getWarrantyId());
        delDto.setWarrantyYears(warranty.getWarrantyYears());
        delDto.setWarrantyPrice(warranty.getWarrantyPrice());
        delDto.setDetails(warranty.getDetails());
        warrantyRepo.deleteById(warrantyId);

        return delDto;
    }

	@Override
	public WarrantyDTO getWarrantyDetails(int warrantyId) {
		// TODO Auto-generated method stub
		Warranty getWar=warrantyRepo.findById(warrantyId).orElse(null);
		
		WarrantyDTO dto=new WarrantyDTO();
		
		dto.setWarrantyId(getWar.getWarrantyId());
		dto.setWarrantyPrice(getWar.getWarrantyPrice());
		dto.setWarrantyYears(getWar.getWarrantyYears());
		
		
		return dto;
	}
}
