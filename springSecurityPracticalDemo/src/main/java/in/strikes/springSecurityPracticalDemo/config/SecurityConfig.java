package in.strikes.springSecurityPracticalDemo.config;

import in.strikes.springSecurityPracticalDemo.entity.CustomUserDetails;
import in.strikes.springSecurityPracticalDemo.service.CustomUserDetailService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Arrays;
import java.util.Base64;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider(CustomUserDetailService userDetails,
                                                               PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userDetails);

        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }
    @Bean
    public SecurityFilterChain SecurityFilterChain(HttpSecurity httpSecurity,
                                                         DaoAuthenticationProvider  provider)
            throws Exception {
        httpSecurity.csrf(csrf -> csrf.disable())
                .authenticationProvider(provider)
                .formLogin(Customizer.withDefaults())
                .httpBasic(Customizer.withDefaults())
                .authorizeHttpRequests(auth->
                        auth.requestMatchers("/api/users/register").permitAll()
                                .anyRequest().authenticated());
        return httpSecurity.build();

    }

    @Bean

    public SecretKey jwtSecretKey(
            @Value("${jwt.secret}") String secret){
        byte[] decodeKey = Base64.getDecoder().decode(secret);

        return new SecretKeySpec(
                decodeKey,
                "HmacSHA256");
    }

    @Bean
    public AuthenticationManager authenticationManagerBean(
            DaoAuthenticationProvider authenticationProvider
    ) throws Exception {
        return new ProviderManager(authenticationProvider);
    }
}