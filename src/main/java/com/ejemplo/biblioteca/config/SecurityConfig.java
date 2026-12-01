
package com.ejemplo.biblioteca.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // Crear usuarios de prueba
    @Bean
    public UserDetailsService userDetailsService() {

        UserDetails admin = User.builder()
                .username("admin")
                .password("{noop}admin123")
                .roles("ADMIN")
                .build();

        UserDetails usuario = User.builder()
                .username("usuario")
                .password("{noop}user123")
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(admin, usuario);
    }

    // Configuración de seguridad
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                // Desactivar CSRF para la API REST
                .csrf(csrf -> csrf.disable())

                // Configurar permisos
                .authorizeHttpRequests(auth -> auth

                        // Solo ADMIN puede eliminar libros
                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/libros/**"
                        ).hasRole("ADMIN")

                        // Todas las demás peticiones requieren autenticación
                        .anyRequest().authenticated()
                )

                // Autenticación HTTP Basic
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
