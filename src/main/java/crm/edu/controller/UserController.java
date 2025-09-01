package crm.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import crm.edu.dto.UserDto;
import crm.edu.dto.UserResponseDto;
import crm.edu.model.User;
import crm.edu.model.UserLogin;
import crm.edu.service.UserService;
@CrossOrigin("*")
@RestController
public class UserController {

	@Autowired
	private UserService userService;
	
	@PostMapping("/create")
	public ResponseEntity<User> createUserDetails(@RequestBody UserDto userDto){
		User createUser=userService.createUserDetails(userDto);
		return new ResponseEntity<>(createUser, HttpStatus.CREATED);
	}
	
	@GetMapping("/fetchall")
	public ResponseEntity<UserResponseDto> getAllUserDetails(){ 
		UserResponseDto getUserResDto=userService.getAllUserDetails();
		return new ResponseEntity<>(getUserResDto, HttpStatus.OK);
	}
	
	@GetMapping("/fetchOne/{userId}")
	public ResponseEntity<UserDto> fetchUserDetails(@PathVariable long userId){
		UserDto fetchUserDto=userService.fetchUserDetails(userId);
		return new ResponseEntity<>(fetchUserDto,HttpStatus.OK);
	}
	
	@PutMapping("/update/{userId}")
	public ResponseEntity<String> updateUserDeatils(@PathVariable long userId, @RequestBody UserDto userDtoUpd){
		
		User updUser=userService.updateUserDeatils(userId, userDtoUpd);
		return new ResponseEntity<>("Data updated Successfully", HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{userId}")
	public ResponseEntity<String> deleteUser(@PathVariable long userId){
	User userDel=userService.deleteUser(userId);
		return new ResponseEntity<String>("deleted successfully", HttpStatus.OK);
	
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody UserLogin login) {
	    System.out.println("Login attempt: " + login);
	    String password = login.getPassword();
	    User user = null;

	    if (login.getMobileNo() != null && !login.getMobileNo().isEmpty()) {
	        user = userService.findByMobile(login.getMobileNo());
	    } else if (login.getEmailId() != null && !login.getEmailId().isEmpty()) {
	        user = userService.findByEmail(login.getEmailId());
	    }

	    if (user == null) {
	        return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
	    }

	    if (!user.getPassword().equals(password)) {
	        return new ResponseEntity<>("Invalid password", HttpStatus.UNAUTHORIZED);
	    }

	    return new ResponseEntity<>(user, HttpStatus.OK);
	}

	
	
//	
//	@PostMapping("/login")
//	public ResponseEntity<User> login(@RequestBody UserLogin login) {
//	    String password = login.getPassword();
//	    User user = null;
//
//	    if (login.getMobileNo() != null && !login.getMobileNo().isEmpty()) {
//	        user = userService.loginByMobileAndPassword(login.getMobileNo(), password);
//	    } else if (login.getEmailId() != null && !login.getEmailId().isEmpty()) {
//	        user = userService.loginByEmailAndPassword(login.getEmailId(), password);
//	    }
//
//	    if (user != null) {
//	        return new ResponseEntity<>(user, HttpStatus.OK);
//	    } else {
//	        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
//	    }
//	}
//	
	
	@PostMapping("/register")
	public ResponseEntity<UserDto> registerUser(@RequestBody UserDto userDto) {
	    UserDto registeredUser = userService.registerUser(userDto);
	    return new ResponseEntity<>(registeredUser, HttpStatus.CREATED);
	}
	
	@PostMapping("/register/no-email")
	public ResponseEntity<UserDto> registerUserNoEmail(@RequestBody UserDto userDto) {
	    UserDto savedUser = userService.registerUserWithoutEmail(userDto);
	    return ResponseEntity.ok(savedUser);
	}

	
	

	@GetMapping("/check-identifier/{identifier}")
	public ResponseEntity<String> checkIdentifier(@PathVariable String identifier) {
	    boolean exists = false;
	    // Simple regex for mobile and email
	    String mobileRegex = "^[6-9]\\d{9}$";
	    String emailRegex = "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$";

	    if (identifier.matches(mobileRegex)) {
	        exists = userService.checkMobileExists(identifier);
	    } else if (identifier.matches(emailRegex)) {
	        exists = userService.checkEmailExists(identifier);
	    } else {
	        return new ResponseEntity<>("Invalid identifier", HttpStatus.BAD_REQUEST);
	    }

	    if (exists) {
	        return new ResponseEntity<>("Identifier already exists", HttpStatus.CONFLICT);
	    } else {
	        return new ResponseEntity<>("Identifier is available", HttpStatus.OK);
	    }
	}

	
	
//	@GetMapping("/check-email/{emailId}")
//    public ResponseEntity<String> checkEmail(@PathVariable String emailId) {
//        boolean exists = userService.checkEmailExists(emailId);
//        if (exists) {
//            return new ResponseEntity<>("Email already exists.", HttpStatus.CONFLICT);
//        } else {
//            return new ResponseEntity<>("Email is available.", HttpStatus.OK);
//        }
//    }

}
