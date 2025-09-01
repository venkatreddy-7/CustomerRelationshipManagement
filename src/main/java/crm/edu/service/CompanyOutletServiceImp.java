package crm.edu.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import crm.edu.dto.CompanyOutletDto;
import crm.edu.model.CompanyOutlet;
import crm.edu.model.User;
import crm.edu.repository.CompanyOutletRepository;
import crm.edu.repository.UserRepository;

@Service
public class CompanyOutletServiceImp implements CompanyOutletService {

    @Autowired
    private CompanyOutletRepository outletRepo;

    @Autowired
    private UserRepository userRepo;

    @Override
    public CompanyOutletDto createOutlet(CompanyOutletDto dto) {
        CompanyOutlet outlet = new CompanyOutlet();
        outlet.setBranchName(dto.getBranchName());
        outlet.setOutletCity(dto.getOutletCity());
        outlet.setOutletState(dto.getOutletState());
        outlet.setOutletPincode(dto.getOutletPincode());
        outlet.setOutletStreet(dto.getOutletStreet());
        outlet.setOutletCategory(dto.getOutletCategory());
        outlet.setOutletmobile(dto.getOutletmobile());
        outlet.setCompanyStatus(dto.getCompanyStatus());
        if (dto.getUserDetails() != null) {
            Long userId = dto.getUserDetails().getUserId();
            User user = userRepo.findById(userId).orElse(null);
            if (user != null) {
                outlet.setUserDetails(user);  // this links the foreign key
                outlet.setCreatedBy(userId.intValue()); // just for audit, optional
            }
        }
           outletRepo.save(outlet);
        return dto;
    }

    @Override
    public List<CompanyOutletDto> getOutletByService(String outletCategory) {
        List<CompanyOutlet> outlets = outletRepo.findByOutletCategoryIgnoreCase(outletCategory);
        
        List<CompanyOutletDto> listDto=new ArrayList<>();
        
        for(CompanyOutlet co:outlets) {
        	CompanyOutletDto dto=new CompanyOutletDto();
        	dto.setBranchName(co.getBranchName());
        	dto.setOutletCity(co.getOutletCity());
        	dto.setOutletState(co.getOutletState());
        	dto.setOutletPincode(co.getOutletPincode());
        	dto.setOutletStreet(co.getOutletStreet());
        	dto.setOutletCategory(co.getOutletCategory());
        	dto.setOutletmobile(co.getOutletmobile());
        	dto.setCompanyStatus(co.getCompanyStatus());
        	listDto.add(dto);  
        }
        
        return listDto;
    }

    @Override
    public List<CompanyOutletDto> getAllOutlets() {
    	
    	 List<CompanyOutlet> outlets = outletRepo.findAll();
         
         List<CompanyOutletDto> listDto=new ArrayList<>();
         
         for(CompanyOutlet co:outlets) {
         	CompanyOutletDto dto=new CompanyOutletDto();
         	dto.setOutletId(co.getOutletId());
         	dto.setBranchName(co.getBranchName());
         	dto.setOutletCity(co.getOutletCity());
         	dto.setOutletState(co.getOutletState());
         	dto.setOutletPincode(co.getOutletPincode());
         	dto.setOutletStreet(co.getOutletStreet());
         	dto.setOutletCategory(co.getOutletCategory());
         	dto.setOutletmobile(co.getOutletmobile());
         	dto.setCompanyStatus(co.getCompanyStatus());
         	dto.setCreatedAt(co.getCreatedAt());
         	dto.setCreatedBy(co.getCreatedBy());
         	dto.setUpdatedAt(co.getUpdatedAt());
         	dto.setUpdatedBy(co.getUpdatedBy());
         	
         	
         	listDto.add(dto);  
         }
    	
        return listDto;
    }

    @Override
    public CompanyOutletDto updateOutlet(int outletId, CompanyOutletDto dto) {
        CompanyOutlet outlet = outletRepo.findById(outletId).orElse(null);
        if (outlet == null) return null;
        outlet.setBranchName(dto.getBranchName());
        outlet.setOutletCity(dto.getOutletCity());
        outlet.setOutletState(dto.getOutletState());
        outlet.setOutletPincode(dto.getOutletPincode());
        outlet.setOutletStreet(dto.getOutletStreet());
        outlet.setOutletCategory(dto.getOutletCategory());
        outlet.setOutletmobile(dto.getOutletmobile());
        outlet.setCompanyStatus(dto.getCompanyStatus());
        outlet.setUpdatedAt(new Date());

        if (dto.getUserDetails() != null) {
            Long userId = dto.getUserDetails().getUserId();
            User user = userRepo.findById(userId).orElse(null);
            if (user != null) {
                outlet.setUserDetails(user); 
                outlet.setUpdatedBy(userId.intValue());
            }
        }

        outletRepo.save(outlet);
        CompanyOutletDto  newDto=new CompanyOutletDto();
        newDto.setBranchName(outlet.getBranchName());
        newDto.setOutletCity(outlet.getOutletCity());
        newDto.setOutletState(outlet.getOutletState());
        newDto.setOutletPincode(outlet.getOutletPincode());
        newDto.setOutletStreet(outlet.getOutletStreet());
        newDto.setOutletCategory(outlet.getOutletCategory());
        newDto.setOutletmobile(outlet.getOutletmobile());
        newDto.setCompanyStatus(outlet.getCompanyStatus());
        return newDto;
    }

    @Override
    public CompanyOutletDto deleteOutlet(int outletId) {
        CompanyOutlet optional = outletRepo.findById(outletId).orElse(null);
        CompanyOutletDto del=new CompanyOutletDto();
        del.setBranchName(optional.getBranchName());
        del.setOutletCity(optional.getOutletCity());
        del.setOutletState(optional.getOutletState());
        del.setOutletPincode(optional.getOutletPincode());
        del.setOutletStreet(optional.getOutletStreet());
        del.setOutletCategory(optional.getOutletCategory());
        del.setOutletmobile(optional.getOutletmobile());
        
        outletRepo.deleteById(outletId);
        
        return del;
    }
    @Override
    public CompanyOutletDto getOutletbyId(int outletId) {
        CompanyOutlet getout = outletRepo.findById(outletId)
            .orElseThrow(() -> new RuntimeException("Outlet not found with ID: " + outletId));

        CompanyOutletDto dto = new CompanyOutletDto();
        dto.setOutletId(getout.getOutletId());
        dto.setBranchName(getout.getBranchName());
        dto.setOutletCity(getout.getOutletCity());
        dto.setOutletStreet(getout.getOutletStreet());
        dto.setOutletState(getout.getOutletState());
        dto.setOutletPincode(getout.getOutletPincode());
        dto.setOutletmobile(getout.getOutletmobile());
        dto.setCompanyStatus(getout.getCompanyStatus());
        dto.setOutletCategory(getout.getOutletCategory());

        return dto;
    }

   
}
