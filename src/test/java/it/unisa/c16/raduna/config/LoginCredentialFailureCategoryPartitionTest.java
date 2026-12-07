package it.unisa.c16.raduna.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.service.LoginInputValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class LoginCredentialFailureCategoryPartitionTest {

    private static final String VALID_EMAIL = "mario.rossi@gmail.com";
    private static final String VALID_PASSWORD = "Password123!";
    private static final String UNREGISTERED_EMAIL = "utente.non.registrato@gmail.com";

    @Mock
    private UserDetailsService userDetailsService;

    private PasswordEncoder passwordEncoder;
    private ValidatingLoginAuthenticationProvider provider;

    @BeforeEach
    void setUp() {
        passwordEncoder = new BCryptPasswordEncoder();
        provider = new ValidatingLoginAuthenticationProvider(
                userDetailsService, passwordEncoder, new LoginInputValidator());
    }

    @Test
    @DisplayName("TC_GPR_6 e TC_GPR_7 non distinguono e-mail assente e password errata")
    void tcGpr6And7CredentialFailuresUseSameMessage() {
        when(userDetailsService.loadUserByUsername(UNREGISTERED_EMAIL))
                .thenThrow(new UsernameNotFoundException("Utente non trovato"));
        when(userDetailsService.loadUserByUsername(VALID_EMAIL))
                .thenReturn(volunteer());

        BadCredentialsException unregisteredEmailFailure =
                authenticate(UNREGISTERED_EMAIL, VALID_PASSWORD);
        BadCredentialsException wrongPasswordFailure =
                authenticate(VALID_EMAIL, "PasswordSbagliata99!");

        assertNotNull(unregisteredEmailFailure.getMessage());
        assertEquals(
                unregisteredEmailFailure.getMessage(),
                wrongPasswordFailure.getMessage());
    }

    private BadCredentialsException authenticate(String email, String password) {
        return assertThrows(
                BadCredentialsException.class,
                () -> provider.authenticate(
                        new UsernamePasswordAuthenticationToken(email, password)));
    }

    private UserDetails volunteer() {
        return User.withUsername(VALID_EMAIL)
                .password(passwordEncoder.encode(VALID_PASSWORD))
                .authorities("ROLE_VOLONTARIO")
                .build();
    }
}
