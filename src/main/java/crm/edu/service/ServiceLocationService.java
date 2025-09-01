package crm.edu.service;

import java.util.List;

import crm.edu.dto.ServiceLocationDTO;

public interface ServiceLocationService {

	ServiceLocationDTO createService(ServiceLocationDTO dto);

	List<ServiceLocationDTO> getAllServiceLocations();

	ServiceLocationDTO updateService(int serviceId, ServiceLocationDTO dto);

	ServiceLocationDTO deleteService(int serviceId);

	ServiceLocationDTO getByServiceLocationId(int serviceId);


}
