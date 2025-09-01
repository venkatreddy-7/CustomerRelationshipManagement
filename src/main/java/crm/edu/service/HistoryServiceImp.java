package crm.edu.service;

import crm.edu.dto.HistoryDTO;
import crm.edu.model.History;
import crm.edu.model.RegisterComplaint;
import crm.edu.repository.HistoryRepository;
import crm.edu.repository.RegisterComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HistoryServiceImp implements HistoryService {

    @Autowired
    private HistoryRepository historyRepo;

    @Autowired
    private RegisterComplaintRepository complaintRepo;

    @Override
    public HistoryDTO createHistory(HistoryDTO dto) {
        History history = new History();
        history.setRecordedDate(dto.getRecordedDate());
        history.setRemarks(dto.getRemarks());

        RegisterComplaint complaint = complaintRepo.findById(dto.getComplaint().getComplaintCode())
                .orElseThrow(() -> new RuntimeException("Complaint not found"));
        history.setComplaint(complaint);

        return dto;
    }

    @Override
    public List<HistoryDTO> getAllHistories() {
    	
    	List<History> lst=historyRepo.findAll();
    	List<HistoryDTO> lstDto= new ArrayList<>();
    	
    	for(History hs:lst) {
    		HistoryDTO dto=new HistoryDTO();
    		dto.setComplaint(hs.getComplaint());
    		dto.setHistoryId(hs.getHistoryId());
    		dto.setRecordedDate(hs.getRecordedDate());
    		dto.setRemarks(hs.getRemarks());
    		
    		lstDto.add(dto);
    	}
        return lstDto;
    }

    @Override
    public HistoryDTO updateHistory(long historyId, HistoryDTO dto) {
        History history = historyRepo.findById(historyId)
                .orElseThrow(() -> new RuntimeException("History not found"));

        history.setRecordedDate(dto.getRecordedDate());
        history.setRemarks(dto.getRemarks());
        historyRepo.save(history);
              
        return dto;
    }

    @Override
    public HistoryDTO deleteHistory(long historyId) {
        History history = historyRepo.findById(historyId).orElse(null);
        HistoryDTO del=new HistoryDTO();
        del.setHistoryId(history.getHistoryId());
        historyRepo.delete(history);
        return del;
    }


}
