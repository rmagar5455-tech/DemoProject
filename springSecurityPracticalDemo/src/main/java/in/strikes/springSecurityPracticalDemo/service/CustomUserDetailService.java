package in.strikes.springSecurityPracticalDemo.service;

import in.strikes.springSecurityPracticalDemo.entity.CustomUserDetails;
import in.strikes.springSecurityPracticalDemo.entity.User;
import in.strikes.springSecurityPracticalDemo.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailService implements UserDetailsService {

    private UserRepository userRepository;

    public CustomUserDetailService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                new UsernameNotFoundException("user not found with username: " ));
        return new CustomUserDetails(user);
    }
}
