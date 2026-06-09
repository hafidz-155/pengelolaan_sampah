package com.sampah.pengelolaan_sampah.config;

import java.io.IOException;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();

    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/register",
                                "/login",
                                "/css/**"
                        ).permitAll()

                        .requestMatchers("/admin/**")
                        .hasRole("ADMIN")

                        .requestMatchers("/user/**")
                        .hasAnyRole("USER", "ADMIN")

                        .anyRequest()
                        .authenticated()
                )

                .formLogin(login -> login

                        .loginPage("/login")

                        .successHandler(
                                new AuthenticationSuccessHandler() {

                                    @Override
                                    public void onAuthenticationSuccess(
                                            HttpServletRequest request,
                                            HttpServletResponse response,
                                            Authentication authentication
                                    ) throws IOException, ServletException {

                                        for (GrantedAuthority authority :
                                                authentication.getAuthorities()) {

                                            if (authority.getAuthority()
                                                    .equals("ROLE_ADMIN")) {

                                                response.sendRedirect(
                                                        "/admin/dashboard"
                                                );

                                                return;
                                            }
                                        }

                                        response.sendRedirect(
                                                "/user/dashboard"
                                        );
                                    }
                                }
                        )

                        .permitAll()
                )

                .logout(logout -> logout

                        .logoutUrl("/logout")

                        .logoutSuccessUrl("/login?logout")

                        .permitAll()
                );

        return http.build();
    }
}