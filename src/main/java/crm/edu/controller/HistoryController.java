package crm.edu.controller;

import crm.edu.dto.HistoryDTO;
import crm.edu.service.HistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
public class HistoryController {

    @Autowired
    private HistoryService historyService;

    @PostMapping("/createHistory")
    public ResponseEntity<String> createHistory(@RequestBody HistoryDTO dto) {
        HistoryDTO created = historyService.createHistory(dto);
        return new ResponseEntity<>("History is added", HttpStatus.CREATED);
    }

    @GetMapping("/fetchAllHistory")
    public ResponseEntity<List<HistoryDTO>> getAllHistory() {
        List<HistoryDTO> all = historyService.getAllHistories();
        return new ResponseEntity<>(all, HttpStatus.OK);
    }

    @PutMapping("/updateHistory/{historyId}")
    public ResponseEntity<HistoryDTO> updateHistory(@PathVariable long historyId, @RequestBody HistoryDTO dto) {
        HistoryDTO updated = historyService.updateHistory(historyId, dto);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/deleteHistory/{historyId}")
    public ResponseEntity<String> deleteHistory(@PathVariable long historyId) {
    	HistoryDTO del= historyService.deleteHistory(historyId);
        return new ResponseEntity<>("History deleted successfully", HttpStatus.OK);
    }
}
