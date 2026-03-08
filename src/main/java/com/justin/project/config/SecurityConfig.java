package com.justin.project.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
            	.anyRequest().permitAll()
               // .requestMatchers("/ws-alerts/**", "/topic/**", "/api/alerts/**", "/test/send-alert").permitAll()
                //.anyRequest().authenticated()
            );
        return http.build();
    }
}	
