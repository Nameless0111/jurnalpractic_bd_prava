package com.mpt.journal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandlerImpl;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import com.mpt.journal.security.InactivityTimeoutFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .addFilterBefore(new InactivityTimeoutFilter(), UsernamePasswordAuthenticationFilter.class)
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login", "/register", "/css/**", "/js/**").permitAll()
                .requestMatchers("/admin/**", "/user-management/**").hasRole("ADMIN")
                .requestMatchers("/manager/**").hasAnyRole("MANAGER", "ADMIN")
                .requestMatchers("/user/**").hasAnyRole("USER", "MANAGER", "ADMIN")
                .anyRequest().authenticated()
            )
            .formLogin(fl -> fl
                .loginPage("/login").permitAll()
                .defaultSuccessUrl("/", true)
            )
            .logout(lo -> lo.logoutUrl("/logout").logoutSuccessUrl("/login?logout").permitAll())
            .sessionManagement(sm -> sm
                .maximumSessions(1)
            )
            .exceptionHandling(eh -> eh.accessDeniedHandler(new AccessDeniedHandlerImpl()));
        return http.build();
    }
}


