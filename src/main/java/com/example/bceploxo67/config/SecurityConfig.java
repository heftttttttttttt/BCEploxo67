package com.example.bceploxo67.config;

import com.example.bceploxo67.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/css/**", "/images/**", "/js/**").permitAll()
                        .requestMatchers("/login", "/registration").permitAll()
                        .requestMatchers("/api/**").permitAll()
                        .requestMatchers("/swagger-ui/**", "/swagger-ui.html",
                                "/v3/api-docs/**", "/v3/api-docs").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/users/**", "/fines/**").hasRole("ADMIN")
                        .requestMatchers("/books/new", "/books/edit/**", "/books/delete").hasAnyRole("ADMIN", "LIBRARIAN")
                        .requestMatchers("/authors/new", "/authors/edit/**", "/authors/delete").hasAnyRole("ADMIN", "LIBRARIAN")
                        .requestMatchers("/genres/new", "/genres/edit/**", "/genres/delete").hasAnyRole("ADMIN", "LIBRARIAN")
                        .requestMatchers("/publishers/new", "/publishers/edit/**", "/publishers/delete").hasAnyRole("ADMIN", "LIBRARIAN")
                        .requestMatchers("/copies/new", "/copies/edit/**", "/copies/delete").hasAnyRole("ADMIN", "LIBRARIAN")
                        .requestMatchers("/loans/**", "/reservations/**").hasAnyRole("ADMIN", "LIBRARIAN")
                        .requestMatchers("/", "/catalog", "/search", "/access-denied").permitAll()
                        .anyRequest().authenticated()
                )
                .exceptionHandling(ex -> ex
                        .accessDeniedPage("/access-denied")
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .usernameParameter("username")
                        .passwordParameter("password")
                        .defaultSuccessUrl("/profile", true)
                        .failureUrl("/login?error=true")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                );

        return http.build();
    }
}