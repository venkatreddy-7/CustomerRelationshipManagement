package crm.edu.service;

import java.util.List;

import crm.edu.dto.LogDetailsDTO;
import crm.edu.model.LogDetails;

public interface LogDetailsService {



	String logLogin(LogDetailsDTO request);

	String logLogout(LogDetailsDTO request);



}
