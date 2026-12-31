//this  class is for JWT Autentication filter
/*a filter component that can inspect an incoming http request before request reaches the controller
spring security determine the the request is autenticated and authorized

mainly frontend send repetative autentication request for all service like order profile where filter check the user
and provide continuous and reliable connection ,no need to prove autentication for every feature
*/
 //added spring security dependency
package com.shopsphere.config;

import com.shopsphere.filter.JwtAuthenticationFilter;
import com.shopsphere.service.JwtService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtService jwtService
    ) throws Exception {

        http
                // Disable CSRF for our stateless API
                .csrf(csrf -> csrf.disable())

                // We use JWT instead of HTTP sessions
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                // Configure which endpoints are public
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/users/register",
                                "/api/users/login"
                        ).permitAll()

                        // All other endpoints require authentication
                        .anyRequest().authenticated()
                )

                // Disable default browser-based authentication
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())

                // Add our JWT filter before Spring's username/password filter
                .addFilterBefore(
                        new JwtAuthenticationFilter(jwtService),
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}