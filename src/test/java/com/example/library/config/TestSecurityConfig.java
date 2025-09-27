package com.example.library.config;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@TestConfiguration
public class TestSecurityConfig {

    @Bean
    public InMemoryUserDetailsManager userDetailsService() {
        // Create a user for Basic Auth in tests
        UserDetails user = User.withDefaultPasswordEncoder() // For tests only
                .username("admin")
                .password("adminpass")
                .roles("USER")
                .build();
        return new InMemoryUserDetailsManager(user);
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable() // Disable CSRF for tests
                .authorizeHttpRequests()
                .requestMatchers("/api/auth/register").permitAll() // Allow register endpoint
                .anyRequest().authenticated()
                .and()
                .httpBasic();
        return http.build();
    }
}
