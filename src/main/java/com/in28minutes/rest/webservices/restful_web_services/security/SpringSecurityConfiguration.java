package com.in28minutes.rest.webservices.restful_web_services.security;

import static org.springframework.security.config.Customizer.withDefaults;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SpringSecurityConfiguration {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {

        // 1) All requests should be authenticated
        http.authorizeHttpRequests(auth -> auth.anyRequest().authenticated());
        // 2) If a request is not authenticated, a web page is shown
        http.httpBasic(withDefaults());
        // 3) CSRF -> POST, PUT
        http.csrf(csrf -> csrf.disable());

        // If we left only this return at the function body, we overwrite the default functionality implemented by
        // Starter Security, so no credentials are verified
        return http.build();
    }
}
