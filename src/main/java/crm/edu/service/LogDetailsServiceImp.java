
package crm.edu.service;


import crm.edu.dto.LogDetailsDTO;
import crm.edu.model.LogDetails;
import crm.edu.model.User;
import crm.edu.repository.LogDetailsRepository;
import crm.edu.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class LogDetailsServiceImp implements LogDetailsService {

    @Autowired
    private LogDetailsRepository logDetailsRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public String logLogin(LogDetailsDTO request) {
        User user = userRepository.findById(request.getUser().getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        LogDetails log = new LogDetails();
        log.setUser(user);
        log.setLogLatitude(request.getLogLatitude());
        log.setLogLongitude(request.getLogLongitude());
        log.setInTime(LocalDateTime.now());

        logDetailsRepository.save(log);
        return "Login location logged successfully";
    }

    @Override
    public String logLogout(LogDetailsDTO request) {
        User user = userRepository.findById(request.getUser().getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        LogDetails latestLog = logDetailsRepository.findTopByUserOrderByInTimeDesc(user);
        if (latestLog != null) {
            latestLog.setOutTime(LocalDateTime.now());
            latestLog.setLogLatitude(request.getLogLatitude());
            latestLog.setLogLongitude(request.getLogLongitude());
            logDetailsRepository.save(latestLog);
        }
        return "Logout location logged successfully";
    }
}
