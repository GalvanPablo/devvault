package com.devvault.api.config;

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
            // Desactivamos CSRF temporalmente solo para probar /graphql desde GraphiQL en desarrollo
            .csrf(csrf -> csrf.ignoringRequestMatchers("/graphql"))
            .authorizeHttpRequests(auth -> auth
                // Permitimos acceso libre a GraphiQL y al endpoint GraphQL durante la Fase 2
                .requestMatchers("/graphiql/**", "/graphql/**").permitAll()
                .anyRequest().authenticated()
            );

        return http.build();
    }
}
