package it.unisa.c16.raduna.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(Customizer.withDefaults())
                .authorizeHttpRequests(authorize -> authorize
                .requestMatchers(HttpMethod.GET, "/pubblico-amministratore/registrazione")
                .permitAll()
                .requestMatchers(HttpMethod.POST, "/pubblico-amministratore/registrazione")
                .permitAll()
                .requestMatchers("/pubblico-amministratore/emergenze/**")
                .hasRole("PUBBLICO_AMMINISTRATORE")
                .requestMatchers(
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/webjars/**",
                        "/favicon.ico",
                        "/error")
                .permitAll()
                .anyRequest()
                .authenticated())
                .formLogin(Customizer.withDefaults());
        return http.build();
    }
}
