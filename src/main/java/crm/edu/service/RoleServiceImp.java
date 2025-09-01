package crm.edu.service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import crm.edu.model.Role;

import crm.edu.repository.RoleRepository;

@Service
public class RoleServiceImp implements RoleService{

	@Autowired
	private RoleRepository rollRepository;
	
	@Override
	public Role createRollData(Role role) {
		// TODO Auto-generated method stub
		return rollRepository.save(role);
	}

	@Override
	public Role updateRoleData(int roleId, Role role) {
		// TODO Auto-generated method stub
		Role roleData=rollRepository.findById(roleId).orElse(null);
		
		roleData.setRoleName(role.getRoleName());
		rollRepository.save(roleData);
		return roleData;
	}

}
