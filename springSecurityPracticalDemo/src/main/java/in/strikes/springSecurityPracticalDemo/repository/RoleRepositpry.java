package in.strikes.springSecurityPracticalDemo.repository;

import in.strikes.springSecurityPracticalDemo.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepositpry extends JpaRepository<Role,Long> {

    Optional<Role> findByName(String name);
}
