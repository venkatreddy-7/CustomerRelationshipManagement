package crm.edu.service;

import java.util.List;

import crm.edu.dto.CompanyOutletDto;

public interface CompanyOutletService {

	CompanyOutletDto createOutlet(CompanyOutletDto dto);

	List<CompanyOutletDto> getAllOutlets();

	CompanyOutletDto updateOutlet(int outletId, CompanyOutletDto dto);

	CompanyOutletDto deleteOutlet(int outletId);

	List<CompanyOutletDto> getOutletByService(String outletCategory);

	CompanyOutletDto getOutletbyId(int outletId);


}
