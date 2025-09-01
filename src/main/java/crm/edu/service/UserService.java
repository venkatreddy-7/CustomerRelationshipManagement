package crm.edu.service;

import crm.edu.dto.UserDto;
import crm.edu.dto.UserResponseDto;
import crm.edu.model.User;

public interface UserService {

	User createUserDetails(UserDto userDto);

	UserResponseDto getAllUserDetails();

	User updateUserDeatils(long userId, UserDto userDtoUpd);

	User deleteUser(long userId);

//	User postByMobileandPassword(String userMobileNo, String userPassword);

	UserDto fetchUserDetails(long userId);

	User loginByMobileAndPassword(String mobileNo, String password);

	User loginByEmailAndPassword(String emailId, String password);

	UserDto registerUser(UserDto userDto);

	boolean checkEmailExists(String emailId);

	User findByMobile(String mobileNo);

	User findByEmail(String emailId);

	boolean checkMobileExists(String identifier);

	UserDto registerUserWithoutEmail(UserDto userDto);

}
