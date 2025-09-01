
package crm.edu.controller;

import crm.edu.dto.LogDetailsDTO;

import crm.edu.service.LogDetailsService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class LogDetailsController {

    @Autowired
    private LogDetailsService logService;

    @PostMapping("/user/login")
    public String logLogin(@RequestBody LogDetailsDTO request) {
        return logService.logLogin(request);
    }

    @PostMapping("/logout")
    public String logLogout(@RequestBody LogDetailsDTO request) {
        return logService.logLogout(request);
    }
}
