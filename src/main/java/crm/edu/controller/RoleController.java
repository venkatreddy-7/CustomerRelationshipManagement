package crm.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import crm.edu.model.Role;
import crm.edu.service.RoleService;

@RestController
public class RoleController {

	@Autowired
	private RoleService rollService;
	
	@PostMapping("/createRoll")
	public ResponseEntity<String> createRollData(@RequestBody Role role){
		Role creRole=rollService.createRollData(role);
		return new ResponseEntity<String>("Roll Data is successfully added", HttpStatus.CREATED);
	}
	
	@PutMapping("/updRole/{roleId}")
	public ResponseEntity<Role> updateRoleData(@PathVariable int roleId, @RequestBody Role role){
		Role upd=rollService.updateRoleData(roleId, role);
		return new ResponseEntity<>(upd, HttpStatus.OK);
	}
}
