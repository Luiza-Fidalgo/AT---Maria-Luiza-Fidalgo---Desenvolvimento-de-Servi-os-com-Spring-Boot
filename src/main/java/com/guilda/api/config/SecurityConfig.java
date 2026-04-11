package com.guilda.api.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Value("${app.security.admin.username}")
    private String adminUsername;

    @Value("${app.security.admin.password}")
    private String adminPassword;

    @Value("${app.security.operator.username}")
    private String operatorUsername;

    @Value("${app.security.operator.password}")
    private String operatorPassword;

    @Value("${app.security.viewer.username}")
    private String viewerUsername;

    @Value("${app.security.viewer.password}")
    private String viewerPassword;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable)
                .httpBasic(Customizer.withDefaults())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/actuator/health", "/actuator/info").permitAll()
                        .requestMatchers("/actuator/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/operacoes-matematicas/**")
                        .hasAnyRole("LEITOR", "OPERADOR", "ADMIN")
                        .requestMatchers(HttpMethod.POST, "/operacoes-matematicas/**")
                        .hasAnyRole("OPERADOR", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/organizacoes/**", "/usuarios/**", "/aventureiros/**", "/missoes/**", "/produtos/**")
                        .hasAnyRole("LEITOR", "OPERADOR", "ADMIN")
                        .requestMatchers(HttpMethod.POST, "/organizacoes/**", "/usuarios/**", "/aventureiros/**", "/missoes/**", "/produtos/**")
                        .hasAnyRole("OPERADOR", "ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/aventureiros/**", "/missoes/**")
                        .hasAnyRole("OPERADOR", "ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/aventureiros/**", "/missoes/**")
                        .hasAnyRole("OPERADOR", "ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/aventureiros/**", "/missoes/**")
                        .hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .build();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        UserDetails admin = User.withUsername(adminUsername)
                .password(passwordEncoder.encode(adminPassword))
                .roles("ADMIN")
                .build();

        UserDetails operador = User.withUsername(operatorUsername)
                .password(passwordEncoder.encode(operatorPassword))
                .roles("OPERADOR")
                .build();

        UserDetails leitor = User.withUsername(viewerUsername)
                .password(passwordEncoder.encode(viewerPassword))
                .roles("LEITOR")
                .build();

        return new InMemoryUserDetailsManager(admin, operador, leitor);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
