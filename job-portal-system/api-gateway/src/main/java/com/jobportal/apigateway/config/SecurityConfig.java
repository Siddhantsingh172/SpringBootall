package com.jobportal.apigateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeExchange(exchange -> exchange

                // ✅ public endpoints
                .pathMatchers(
                        "/api/users/login",
                        "/api/users/register",
                        "/swagger-ui.html",
                        "/swagger-ui/**",
                        "/v3/api-docs/**",
                        "/*/v3/api-docs/**",
                        "/webjars/**",
                        "/swagger-resources/**",
                        "/actuator/**"
                ).permitAll()

                // ✅ everything else secured
                .anyExchange().authenticated()
            )
            .httpBasic(httpBasic -> httpBasic.disable())   // ❌ disable login popup
            .formLogin(form -> form.disable());            // ❌ disable form login

        return http.build();
    }
}