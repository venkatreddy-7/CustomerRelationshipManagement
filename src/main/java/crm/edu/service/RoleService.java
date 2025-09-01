package crm.edu.service;

import crm.edu.model.Role;

public interface RoleService {

	Role createRollData(Role role);

	Role updateRoleData(int roleId, Role role);

}
