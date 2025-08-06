package com.example.uber.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        // Allow public access to the GET /reviews endpoint
                        .requestMatchers("/reviews").permitAll()
                        .requestMatchers("/review").permitAll()
                        .requestMatchers("/driver").permitAll()
                        // Require authentication for all other requests
                        .anyRequest().authenticated()
                )
                .csrf(csrf -> csrf.disable()); // Often disabled for stateless APIs

        return http.build();
    }
}