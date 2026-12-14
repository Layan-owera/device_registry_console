package org.example;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        RequestMatcher apiMatcher =
                request -> request.getServletPath().startsWith("/api/");

        http
                .authorizeHttpRequests(requests -> requests

                        .requestMatchers("/login").permitAll()

                        .requestMatchers("/devices")
                        .hasAnyRole("VIEWER", "ADMIN")

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/devices",
                                "/api/devices/**"
                        )
                        .hasAnyRole("VIEWER", "ADMIN")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/devices"
                        )
                        .hasRole("ADMIN")

                        .requestMatchers("/api/**").denyAll()

                        .anyRequest().permitAll()
                )

                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/devices", true)
                        .permitAll()
                )

                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                )

                .exceptionHandling(exceptions -> exceptions
                        .defaultAuthenticationEntryPointFor(
                                new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED),
                                apiMatcher
                        )
                );

        // CSRF remains enabled by default.
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(
            PasswordEncoder passwordEncoder,

            @Value("${app.security.viewer.username}")
            String viewerUsername,

            @Value("${app.security.viewer.password}")
            String viewerPassword,

            @Value("${app.security.admin.username}")
            String adminUsername,

            @Value("${app.security.admin.password}")
            String adminPassword
    ) {

        UserDetails viewer = User.withUsername(viewerUsername)
                .password(passwordEncoder.encode(viewerPassword))
                .roles("VIEWER")
                .build();

        UserDetails admin = User.withUsername(adminUsername)
                .password(passwordEncoder.encode(adminPassword))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(viewer, admin);
    }
}