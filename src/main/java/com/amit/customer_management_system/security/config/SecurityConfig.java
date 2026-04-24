package com.amit.customer_management_system.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
public class SecurityConfig {


//    @Bean
//    public BCryptPasswordEncoder bCryptPasswordEncoder() {
//        return new BCryptPasswordEncoder();
//    }

//    @Bean
//    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//        http.
//                csrf(csrf -> csrf.disable())
//                        .authorizeHttpRequests(
//                                authorizeRequests -> authorizeRequests.requestMatchers("/api/customer/**","/login")
//                                                .authenticated().
////                                permitAll().
//                                anyRequest().
//                                authenticated()
//                        );

@Bean
SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http.
            csrf(csrf -> csrf.disable())
            .sessionManagement(sessionManagement ->sessionManagement.sessionCreationPolicy(SessionCreationPolicy.ALWAYS))
            .authorizeHttpRequests(
                    authorizeRequests -> authorizeRequests.
                            requestMatchers("/login").permitAll().
                            requestMatchers("/api/customer/**").authenticated().
                            anyRequest().authenticated()
            )// ADD THIS: This generates the default Spring Login Page
//            .formLogin(Customizer.withDefaults())

            .formLogin(   form -> form
                .defaultSuccessUrl("/api/customer/7", true)
                .permitAll()
            )
            // ADD THIS: This allows Postman to send 'Basic Auth' headers
            .httpBasic(Customizer.withDefaults());
    return http.build() ;
    }
}
