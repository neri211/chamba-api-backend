package com.chamba.api.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // 1. Mandamos llamar a nuestro cadenero
    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // 1. LA PUERTA PÚBLICA: Todos pueden entrar al Login para sacar su gafete
                        .requestMatchers("/api/profesionales/login", "/api/profesionales/generar-hash", "/ws/**", "/api/solicitudes/simular-cliente", "/api/pagos/**").permitAll()

                        // 2. LA BÓVEDA CERRADA: Cualquier otra ruta requiere gafete obligatorio
                        .anyRequest().authenticated()
                )
                // 3. Ponemos a nuestro guardia (JwtFilter) a revisar antes que nadie
                .addFilterBefore(jwtFilter, org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}