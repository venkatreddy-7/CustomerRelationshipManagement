package crm.edu.dto;

import java.util.List;

import lombok.Data;

@Data
public class UserResponseDto {

	private List<UserDto> userDtoList;
	private long noOfRecords;
}
