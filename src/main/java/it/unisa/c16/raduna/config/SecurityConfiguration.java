package it.unisa.c16.raduna.config;

import it.unisa.c16.raduna.control.LogoutControl;
import it.unisa.c16.raduna.service.LoginInputException;
import it.unisa.c16.raduna.service.LoginInputValidator;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@Import(LogoutControl.class)
@EnableWebSecurity
public class SecurityConfiguration {

    private static final String PUBLIC_ADMIN_ROLE = "ROLE_PUBBLICO_AMMINISTRATORE";
    private static final String VOLUNTEER_ROLE = "ROLE_VOLONTARIO";

    private final LogoutControl logoutControl;

    public SecurityConfiguration(LogoutControl logoutControl) {
        this.logoutControl = logoutControl;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder,
            LoginInputValidator loginInputValidator) throws Exception {
        http.csrf(Customizer.withDefaults())
                .authorizeHttpRequests(authorize -> authorize
                .requestMatchers("/", "/login")
                .permitAll()
                .requestMatchers(HttpMethod.GET, "/pubblico-amministratore/registrazione")
                .permitAll()
                .requestMatchers(HttpMethod.POST, "/pubblico-amministratore/registrazione")
                .permitAll()
                .requestMatchers(HttpMethod.GET, "/volontario/registrazione")
                .permitAll()
                .requestMatchers(HttpMethod.POST, "/volontario/registrazione")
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
                .requestMatchers("/pubblico-amministratore/**")
                .hasAuthority(PUBLIC_ADMIN_ROLE)
                .requestMatchers("/volontario/**")
                .hasAuthority(VOLUNTEER_ROLE)
                .anyRequest()
                .authenticated())
                .authenticationProvider(new ValidatingLoginAuthenticationProvider(
                        userDetailsService, passwordEncoder, loginInputValidator))
                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .usernameParameter("email")
                        .passwordParameter("password")
                        .successHandler((request, response, authentication) -> {
                            String dashboard = dashboardPath(authentication);
                            if (dashboard == null) {
                                response.sendError(HttpServletResponse.SC_FORBIDDEN);
                                return;
                            }
                            response.sendRedirect(request.getContextPath() + dashboard);
                        })
                        .failureHandler((request, response, exception) -> {
                            String errore;
                            if (exception instanceof LoginInputException inputException) {
                                errore = inputException.getErrorCode();
                            } else if (exception instanceof AuthenticationServiceException) {
                                errore = "tecnico";
                            } else {
                                errore = "credenziali";
                            }
                            response.sendRedirect(
                                    request.getContextPath() + "/login?errore=" + errore);
                        })
                        .permitAll())
                        .logout(logout -> logout
                                .logoutUrl("/logout")
                                .invalidateHttpSession(true)
                                .clearAuthentication(true)
                                .deleteCookies("JSESSIONID")
                                .logoutSuccessHandler(logoutControl)
                                .permitAll());
        return http.build();
    }

    private String dashboardPath(Authentication authentication) {
        if (hasAuthority(authentication, PUBLIC_ADMIN_ROLE)) {
            return "/pubblico-amministratore/dashboard";
        }
        if (hasAuthority(authentication, VOLUNTEER_ROLE)) {
            return "/volontario/dashboard";
        }
        return null;
    }

    private boolean hasAuthority(Authentication authentication, String authority) {
        return authentication.getAuthorities().stream()
                .anyMatch(grantedAuthority ->
                        authority.equals(grantedAuthority.getAuthority()));
    }
}
