package in.strikes.springSecurityPracticalDemo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import in.strikes.springSecurityPracticalDemo.dto.UserRegisterRequestDto;
import in.strikes.springSecurityPracticalDemo.dto.UserRegisterResponseDto;
import in.strikes.springSecurityPracticalDemo.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private AuthService authService;

    private UserController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/hello")
    public String sayHello(Authentication authentication) {


        return "Hello, YOU are Logged in as" +authentication.getName();
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(
            @RequestBody UserRegisterRequestDto RegisterRequestDto) {
        UserRegisterResponseDto userRegisterResponseDto = authService.register(RegisterRequestDto);
        return ResponseEntity.ok(userRegisterResponseDto);

    }

//    @GetMapping("/token")
//    public CsrfToken getCsrfToken(CsrfToken csrfToken) {
//        return csrfToken;
//
//    }
}
