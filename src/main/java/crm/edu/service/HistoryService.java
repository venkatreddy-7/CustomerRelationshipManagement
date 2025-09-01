package crm.edu.service;

import java.util.List;

import crm.edu.dto.HistoryDTO;

public interface HistoryService {

	HistoryDTO createHistory(HistoryDTO dto);

	List<HistoryDTO> getAllHistories();

	HistoryDTO updateHistory(long historyId, HistoryDTO dto);

	HistoryDTO deleteHistory(long historyId);

	

}
