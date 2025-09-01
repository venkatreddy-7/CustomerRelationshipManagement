package crm.edu.dto;

import java.util.Date;

import crm.edu.model.RegisterComplaint;
import lombok.Data;

@Data
public class HistoryDTO {

	private long historyId;
	private Date recordedDate;
	private String remarks;
	
	
	private RegisterComplaint complaint;
}
