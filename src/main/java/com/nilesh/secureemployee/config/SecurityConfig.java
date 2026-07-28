package com.nilesh.secureemployee.config;

import com.nilesh.secureemployee.service.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;

    public SecurityConfig(CustomUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http

            .authorizeHttpRequests(auth -> auth

                // Public URLs
                .requestMatchers(
                        "/login",
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/h2-console/**"
                ).permitAll()

                // Only ADMIN can access these URLs
                .requestMatchers(
                        "/employees/new",
                        "/employees/edit/**",
                        "/employees/update/**",
                        "/employees/delete/**"
                ).hasRole("ADMIN")

                // ADMIN and EMPLOYEE can view employees
                .requestMatchers("/employees/**")
                .hasAnyRole("ADMIN", "EMPLOYEE")

                // Every other request requires login
                .anyRequest()
                .authenticated()

            )

            .userDetailsService(userDetailsService)

            .csrf(csrf -> csrf
                    .ignoringRequestMatchers("/h2-console/**")
            )

            .headers(headers -> headers
                    .frameOptions(frame -> frame.sameOrigin())
            )

            .formLogin(form -> form

                    .loginPage("/login")

                    .loginProcessingUrl("/login")

                    .defaultSuccessUrl("/employees", true)

                    .failureUrl("/login?error")

                    .permitAll()

            )

            .logout(logout -> logout

                    .logoutUrl("/logout")

                    .logoutSuccessUrl("/login?logout")

                    .permitAll()

            );

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration)
            throws Exception {

        return configuration.getAuthenticationManager();

    }

}