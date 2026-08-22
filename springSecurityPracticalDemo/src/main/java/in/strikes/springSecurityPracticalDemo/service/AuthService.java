package in.strikes.springSecurityPracticalDemo.service;

import in.strikes.springSecurityPracticalDemo.dto.UserRegisterRequestDto;
import in.strikes.springSecurityPracticalDemo.dto.UserRegisterResponseDto;
import in.strikes.springSecurityPracticalDemo.entity.Role;
import in.strikes.springSecurityPracticalDemo.entity.User;
import in.strikes.springSecurityPracticalDemo.repository.RoleRepositpry;
import in.strikes.springSecurityPracticalDemo.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private UserRepository userRepository;
    private RoleRepositpry  roleRepository;
    private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();


    public AuthService(UserRepository userRepository, RoleRepositpry  roleRepository) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;

    }

    public UserRegisterResponseDto register(UserRegisterRequestDto userRegisterRequestDto) {

        User user = new User();
        user.setUsername(userRegisterRequestDto.getUsername());

        String encodedPassword =
                passwordEncoder.encode(userRegisterRequestDto.getPassword());

        user.setPassword(encodedPassword);
        user.setEnabled(true);

        Role  role = roleRepository.findByName("Role_User").get();
        user.getRoles().add(role);

        userRepository.save(user);
        UserRegisterResponseDto userRegisterResponseDto = new UserRegisterResponseDto();

         userRegisterResponseDto.setUserName(user.getUsername());
         userRegisterResponseDto.setMessage("User Saved Successfully");

         return userRegisterResponseDto;
    }
}
