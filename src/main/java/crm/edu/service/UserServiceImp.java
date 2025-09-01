package crm.edu.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import crm.edu.dto.UserDto;
import crm.edu.dto.UserResponseDto;
import crm.edu.model.Role;
import crm.edu.model.User;
import crm.edu.repository.RoleRepository;
import crm.edu.repository.UserRepository;

@Service
public class UserServiceImp implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Override
    public User createUserDetails(UserDto userDto) {
        User createUser = new User();
        createUser.setUserName(userDto.getUserName());
        createUser.setMobileNo(userDto.getMobileNo());
        createUser.setEmailId(userDto.getEmailId());
        createUser.setPassword(userDto.getPassword());
        createUser.setDoorNo(userDto.getDoorNo());
        createUser.setStreet(userDto.getStreet());
        createUser.setCity(userDto.getCity());
        createUser.setState(userDto.getState());
        createUser.setPincode(userDto.getPincode());
        createUser.setCreatedBy(userDto.getCreatedBy());
        createUser.setCreatedAt(userDto.getCreatedAt());
        createUser.setUpdatedBy(userDto.getUpdatedBy());
        createUser.setUpdatedAt(userDto.getUpdatedAt());
        createUser.setTechStatus(userDto.getTechStatus());

        Role creRole = roleRepository.findById(userDto.getRole().getRoleId()).orElse(null);
        createUser.setRole(creRole);

        userRepository.save(createUser);
        return createUser;
    }

    @Override
    public UserResponseDto getAllUserDetails() {
        List<User> userList = userRepository.findAll();
        List<UserDto> userDtoData = new ArrayList<>();

        for (User u : userList) {
            UserDto userDto = new UserDto();
            userDto.setUserId(u.getUserId());
            userDto.setUserName(u.getUserName());
            userDto.setMobileNo(u.getMobileNo());
            userDto.setEmailId(u.getEmailId());
            userDto.setPassword(u.getPassword());
            userDto.setDoorNo(u.getDoorNo());
            userDto.setStreet(u.getStreet());
            userDto.setCity(u.getCity());
            userDto.setState(u.getState());
            userDto.setPincode(u.getPincode());
            userDto.setCreatedBy(u.getCreatedBy());
            userDto.setCreatedAt(u.getCreatedAt());
            userDto.setUpdatedBy(u.getUpdatedBy());
            userDto.setUpdatedAt(u.getUpdatedAt());
            userDto.setTechStatus(u.getTechStatus());
            userDto.setRole(u.getRole());
            userDtoData.add(userDto);
        }
        
        UserResponseDto responseDto = new UserResponseDto();
        responseDto.setUserDtoList(userDtoData);
        responseDto.setNoOfRecords(userRepository.count());

        return responseDto;
    }

    @Override
    public User updateUserDeatils(long userId, UserDto userDtoUpd) {
        User oldUser = userRepository.findById(userId).orElse(null);
        if (oldUser == null) return null;
        oldUser.setUserName(userDtoUpd.getUserName());
        oldUser.setMobileNo(userDtoUpd.getMobileNo());
        oldUser.setEmailId(userDtoUpd.getEmailId());
        oldUser.setDoorNo(userDtoUpd.getDoorNo());
        oldUser.setStreet(userDtoUpd.getStreet());
        oldUser.setCity(userDtoUpd.getCity());
        oldUser.setState(userDtoUpd.getState());
        oldUser.setPincode(userDtoUpd.getPincode());
        oldUser.setUpdatedAt(userDtoUpd.getUpdatedAt());
        oldUser.setUpdatedBy(userDtoUpd.getUpdatedBy());
        String previousStatus = oldUser.getTechStatus();
        String newStatus = userDtoUpd.getTechStatus();
        oldUser.setTechStatus(newStatus);
        if (!"Active".equalsIgnoreCase(previousStatus) && "Active".equalsIgnoreCase(newStatus)) {
            String generatedPassword = generatePasswordFromUserName(oldUser.getUserName());
            oldUser.setPassword(generatedPassword);

            // ✅ Send email with credentials
            emailService.sendRegistrationEmail(
                oldUser.getEmailId(),
                oldUser.getUserName(),
                oldUser.getMobileNo(),
                generatedPassword
            );
        }
        Role roleData = roleRepository.findById(userDtoUpd.getRole().getRoleId()).orElse(null);
        oldUser.setRole(roleData);

        userRepository.save(oldUser);
        return oldUser;
   }

    private String generatePasswordFromUserName(String userName) {
		// TODO Auto-generated method stub
    	String base = userName.replaceAll("\\s+", "");
        return Character.toUpperCase(base.charAt(0)) + base.substring(1) + "@123";
	}

	@Override
    public User deleteUser(long userId) {
        User userDel = userRepository.findById(userId).orElse(null);
        if (userDel != null) {
            userRepository.deleteById(userId);
        }
        return userDel;
    }

    @Override
    public User loginByMobileAndPassword(String mobileNo, String password) {
        return userRepository.findByMobileNoAndPassword(mobileNo, password);
    }

    @Override
    public User loginByEmailAndPassword(String emailId, String password) {
        return userRepository.findByEmailIdAndPassword(emailId, password);
    }

    @Override
    public UserDto fetchUserDetails(long userId) {
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) return null;

        UserDto userDto = new UserDto();
        userDto.setUserName(user.getUserName());
        userDto.setMobileNo(user.getMobileNo());
        userDto.setEmailId(user.getEmailId());
        userDto.setPassword(user.getPassword());
        userDto.setDoorNo(user.getDoorNo());
        userDto.setStreet(user.getStreet());
        userDto.setCity(user.getCity());
        userDto.setState(user.getState());
        userDto.setPincode(user.getPincode());
        userDto.setCreatedBy(user.getCreatedBy());
        userDto.setCreatedAt(user.getCreatedAt());
        userDto.setUpdatedBy(user.getUpdatedBy());
        userDto.setUpdatedAt(user.getUpdatedAt());
        userDto.setTechStatus(user.getTechStatus());

        Role role = roleRepository.findById(user.getRole().getRoleId()).orElse(null);
        userDto.setRole(role);

        return userDto;
    }
    
    
    @Autowired
    private EmailService emailService;
    
    public UserDto registerUser(UserDto userDto) {
        // Generate password
        String generatedPassword = userDto.getUserName().replaceAll("\\s+", "");
        generatedPassword = Character.toUpperCase(generatedPassword.charAt(0)) + generatedPassword.substring(1) + "@123";

        // Set password and other fields
        userDto.setPassword(generatedPassword);
//        userDto.setTechStatus("Pending");

        // Determine roleId: default to 2 if not provided or invalid
        int roleId = 2;

        if (userDto.getRole() != null && userDto.getRole().getRoleId() != 0) { 
            // note: primitive int defaults to 0, so check for !=0 instead of != null
            roleId = userDto.getRole().getRoleId();
        }

        Role role = roleRepository.findById(roleId)
            .orElse(null);

        userDto.setRole(role);


        User user = mapToEntity(userDto);
        User savedUser = userRepository.save(user);

        // Send email
        emailService.sendRegistrationEmail(user.getEmailId(), user.getUserName(), user.getMobileNo(), generatedPassword);


        return mapToDto(savedUser);
    }

    
    public UserDto registerUserWithoutEmail(UserDto userDto) {
        // Generate password
        String generatedPassword = userDto.getUserName().replaceAll("\\s+", "");
        generatedPassword = Character.toUpperCase(generatedPassword.charAt(0)) + generatedPassword.substring(1) + "@123";

        userDto.setPassword(generatedPassword);

        // Default roleId to 2 if not provided
        int roleId = 2;
        if (userDto.getRole() != null && userDto.getRole().getRoleId() != 0) {
            roleId = userDto.getRole().getRoleId();
        }

        Role role = roleRepository.findById(roleId).orElse(null);
        userDto.setRole(role);

        User user = mapToEntity(userDto);
        User savedUser = userRepository.save(user);

        // ❌ DO NOT send email

        return mapToDto(savedUser);
    }

    
    
//    public UserDto createUserByAdmin(UserDto userDto) {
//        // Generate password
//        String generatedPassword = userDto.getUserName().replaceAll("\\s+", "");
//        generatedPassword = Character.toUpperCase(generatedPassword.charAt(0)) + generatedPassword.substring(1) + "@123";
//        userDto.setPassword(generatedPassword);
//
//        // Set default techStatus as Active if not provided
//        if (userDto.getTechStatus() == null || userDto.getTechStatus().isEmpty()) {
//            userDto.setTechStatus("Active");
//        }
//
//        Role role = roleRepository.findById(userDto.getRole().getRoleId())
//                .orElse(null);
//        userDto.setRole(role);
//
//        User user = mapToEntity(userDto);
//        User savedUser = userRepository.save(user);
//
//        emailService.sendRegistrationEmail(user.getEmailId(), user.getUserName(), user.getMobileNo(), generatedPassword);
//
//        return mapToDto(savedUser);
//    }

    
    
    private User mapToEntity(UserDto dto) {
        User user = new User();
        user.setUserName(dto.getUserName());
        user.setMobileNo(dto.getMobileNo());
        user.setEmailId(dto.getEmailId());
        user.setPassword(dto.getPassword());
        user.setDoorNo(dto.getDoorNo());
        user.setStreet(dto.getStreet());
        user.setCity(dto.getCity());
        user.setState(dto.getState());
        user.setPincode(dto.getPincode());
        user.setCreatedBy(dto.getCreatedBy());
        user.setCreatedAt(dto.getCreatedAt());
        user.setUpdatedBy(dto.getUpdatedBy());
        user.setUpdatedAt(dto.getUpdatedAt());
        user.setTechStatus(dto.getTechStatus());
        user.setRole(dto.getRole());
        return user;
    }

    private UserDto mapToDto(User user) {
        UserDto dto = new UserDto();
        dto.setUserId(user.getUserId());
        dto.setUserName(user.getUserName());
        dto.setMobileNo(user.getMobileNo());
        dto.setEmailId(user.getEmailId());
        dto.setPassword(user.getPassword());
        dto.setDoorNo(user.getDoorNo());
        dto.setStreet(user.getStreet());
        dto.setCity(user.getCity());
        dto.setState(user.getState());
        dto.setPincode(user.getPincode());
        dto.setCreatedBy(user.getCreatedBy());
        dto.setCreatedAt(user.getCreatedAt());
        dto.setUpdatedBy(user.getUpdatedBy());
        dto.setUpdatedAt(user.getUpdatedAt());
        dto.setTechStatus(user.getTechStatus());
        dto.setRole(user.getRole());
        return dto;
    }

	

	@Override
	public User findByMobile(String mobileNo) {
		// TODO Auto-generated method stub
		return userRepository.findByMobileNo(mobileNo).orElse(null);
	}

	@Override
	public User findByEmail(String emailId) {
		// TODO Auto-generated method stub
		return userRepository.findByEmailId(emailId).orElse(null);
	}
	
	@Override
	public boolean checkEmailExists(String identifier) {
		// TODO Auto-generated method stub
		return userRepository.existsByEmailId(identifier);

	}

	@Override
	public boolean checkMobileExists(String identifier) {
		// TODO Auto-generated method stub
		return userRepository.existsByMobileNo(identifier);
	}



}
