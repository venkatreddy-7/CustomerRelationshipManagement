package crm.edu.service;

import crm.edu.dto.ServiceLocationDTO;
import crm.edu.model.ServiceLocation;
import crm.edu.repository.ServiceLocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ServiceLocationServiceImp implements ServiceLocationService {

    @Autowired
    private ServiceLocationRepository serviceRepo;

    @Override
    public ServiceLocationDTO createService(ServiceLocationDTO dto) {
        ServiceLocation service = new ServiceLocation();
        service.setAtClientLocation(dto.getAtClientLocation());
        service.setAtServiceLocation(dto.getAtServiceLocation());

        serviceRepo.save(service);

        ServiceLocationDTO newDto = new ServiceLocationDTO();
        newDto.setServiceId(service.getServiceId());
        newDto.setAtClientLocation(service.getAtClientLocation());
        newDto.setAtServiceLocation(service.getAtServiceLocation());

        return newDto;
    }

    @Override
    public List<ServiceLocationDTO> getAllServiceLocations() {
        List<ServiceLocation> list = serviceRepo.findAll();
        List<ServiceLocationDTO> dtoList = new ArrayList<>();

        for (ServiceLocation loc : list) {
            ServiceLocationDTO dto = new ServiceLocationDTO();
            dto.setServiceId(loc.getServiceId());
            dto.setAtClientLocation(loc.getAtClientLocation());
            dto.setAtServiceLocation(loc.getAtServiceLocation());
            dtoList.add(dto);
        }

        return dtoList;
    }

    @Override
    public ServiceLocationDTO updateService(int serviceId, ServiceLocationDTO dto) {
        ServiceLocation loc = serviceRepo.findById(serviceId).orElse(null);
        if (loc != null) {
            loc.setAtClientLocation(dto.getAtClientLocation());
            loc.setAtServiceLocation(dto.getAtServiceLocation());
            serviceRepo.save(loc);
        }

        ServiceLocationDTO updatedDto = new ServiceLocationDTO();
        updatedDto.setServiceId(loc.getServiceId());
        updatedDto.setAtClientLocation(loc.getAtClientLocation());
        updatedDto.setAtServiceLocation(loc.getAtServiceLocation());

        return updatedDto;
    }

    @Override
    public ServiceLocationDTO deleteService(int serviceId) {
        ServiceLocation loc = serviceRepo.findById(serviceId).orElse(null);

        ServiceLocationDTO dto = new ServiceLocationDTO();
        dto.setServiceId(loc.getServiceId());
        dto.setAtClientLocation(loc.getAtClientLocation());
        dto.setAtServiceLocation(loc.getAtServiceLocation());

        serviceRepo.deleteById(serviceId);

        return dto;
    }

	@Override
	public ServiceLocationDTO getByServiceLocationId(int serviceId) {
		// TODO Auto-generated method stub
		ServiceLocation sl=serviceRepo.findById(serviceId).orElse(null);
		ServiceLocationDTO dto=new ServiceLocationDTO();
		dto.setServiceId(sl.getServiceId());
		dto.setAtClientLocation(sl.getAtClientLocation());
		dto.setAtServiceLocation(sl.getAtServiceLocation());
		
		return dto;
	}
}
