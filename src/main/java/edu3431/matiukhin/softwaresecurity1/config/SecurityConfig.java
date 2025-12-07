package edu3431.matiukhin.softwaresecurity1.config;/*
@author sasha
@project SoftwareSecurity1
@class SecurityConfig
@version 1.0.0
@since 08.11.2025 - 01 - 17
*/
import org.springframework.aop.Advisor;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Role;
import org.springframework.security.authorization.method.AuthorizationManagerBeforeMethodInterceptor;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import  org.springframework.security.core.userdetails.UserDetails;
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)



public class SecurityConfig {


    @Bean
    @Role(BeanDefinition.ROLE_INFRASTRUCTURE)
    public static Advisor preAuthorizeMethodInterceptor() {
        return AuthorizationManagerBeforeMethodInterceptor.preAuthorize();
    }
    @Bean
    public static PasswordEncoder passwordEncoder (){
        return  new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(req -> req.requestMatchers("/index.html").permitAll()
                .requestMatchers("/index.html").permitAll()
                .requestMatchers("/api/v1/products").permitAll()
                /*
                // Admin + Superuser
                .requestMatchers("/api/v1/products/create_product",
                        "/api/v1/products/update_product",
                        "/api/v1/products/users/{id}/role",
                        "/api/v1/products/create").hasAnyRole("ADMIN", "SUPERUSER")

                // Superuser only
                .requestMatchers("/api/v1/products/superuser/users/{id}/block",
                        "/api/v1/products/superuser/users/{id}/unblock").hasRole("SUPERUSER")

                // Role-specific hello
                .requestMatchers("/api/v1/products/hello/admin").hasRole("ADMIN")
                .requestMatchers("/api/v1/products/hello/user").hasRole("USER")
                .requestMatchers("/api/v1/products/hello/superuser").hasRole("SUPERUSER")*/




                .anyRequest().authenticated()).httpBasic(Customizer.withDefaults());
    return http.build();
    }
    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder().encode( "admin"))
                .roles("ADMIN")
                .build();
        UserDetails user = User.builder()
                .username("user")
                .password(passwordEncoder().encode( "user"))
                .roles("USER")
                .build();
        UserDetails superuser = User.builder()
                .username("superuser")
                .password(passwordEncoder().encode( "superuser"))
                .roles("SUPERUSER")
                .build();
        return new InMemoryUserDetailsManager(admin, user, superuser);

    }

}



