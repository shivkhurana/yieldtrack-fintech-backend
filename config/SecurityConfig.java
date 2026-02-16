package com.yieldtrack.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .authorizeRequests()
            .antMatchers("/api/public/**").permitAll() // Login endpoints are open
            .antMatchers("/api/portfolio/**").authenticated() // Portfolio needs login
            .anyRequest().authenticated();
            
        // TODO: Add JWT Filter here to intercept requests
        return http.build();
    }
}