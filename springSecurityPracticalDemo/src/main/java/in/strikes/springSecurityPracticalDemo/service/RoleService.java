package in.strikes.springSecurityPracticalDemo.service;

import in.strikes.springSecurityPracticalDemo.entity.Role;
import in.strikes.springSecurityPracticalDemo.repository.RoleRepositpry;
import org.springframework.stereotype.Service;

@Service
public class RoleService {

    private RoleRepositpry roleRepositpry;

    public RoleService(RoleRepositpry roleRepositpry) {
        this.roleRepositpry = roleRepositpry;
    }

    public void addRole(Role role){
        roleRepositpry.save(role);

    }
}
