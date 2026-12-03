package it.unisa.c16.raduna.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.service.LoginInputException;
import it.unisa.c16.raduna.service.LoginInputValidator;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class ValidatingLoginAuthenticationProviderTest {

    private static final String VALID_EMAIL = "mario.rossi@gmail.com";
    private static final String VALID_PASSWORD = "Password123!";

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
    @DisplayName("TC_GPR_1 rifiuta un formato e-mail non valido")
    void tcGpr1EmailFormatoNonValido() {
        assertValidationError("mario.rossi@gmail", VALID_PASSWORD, "emailFormato");
    }

    @Test
    @DisplayName("TC_GPR_2 rifiuta un'e-mail inferiore a 6 caratteri")
    void tcGpr2EmailTroppoCorta() {
        assertValidationError("a@b.c", VALID_PASSWORD, "emailLunghezza");
    }

    @Test
    @DisplayName("TC_GPR_3 rifiuta un'e-mail superiore a 254 caratteri")
    void tcGpr3EmailTroppoLunga() {
        String email = "a".repeat(250) + "@b.co";

        assertValidationError(email, VALID_PASSWORD, "emailLunghezza");
    }

    @Test
    @DisplayName("TC_GPR_4 rifiuta una password inferiore a 8 caratteri")
    void tcGpr4PasswordTroppoCorta() {
        assertValidationError(VALID_EMAIL, "Pass12!", "passwordLunghezza");
    }

    @Test
    @DisplayName("TC_GPR_5 rifiuta una password superiore a 64 caratteri")
    void tcGpr5PasswordTroppoLunga() {
        String password = "PasswordSicura123!".repeat(4);

        assertValidationError(VALID_EMAIL, password, "passwordLunghezza");
    }

    @Test
    @DisplayName("TC_GPR_6 restituisce un errore generico per e-mail non registrata")
    void tcGpr6EmailNonRegistrata() {
        String email = "utente.non.registrato@gmail.com";
        when(userDetailsService.loadUserByUsername(email))
                .thenThrow(new UsernameNotFoundException("Utente non trovato"));

        assertThrows(
                BadCredentialsException.class,
                () -> authenticate(email, VALID_PASSWORD));

        verify(userDetailsService).loadUserByUsername(email);
    }

    @Test
    @DisplayName("TC_GPR_7 restituisce un errore generico per password errata")
    void tcGpr7PasswordNonCorrispondente() {
        when(userDetailsService.loadUserByUsername(VALID_EMAIL))
                .thenReturn(volunteer(VALID_EMAIL, VALID_PASSWORD));

        assertThrows(
                BadCredentialsException.class,
                () -> authenticate(VALID_EMAIL, "PasswordSbagliata99!"));

        verify(userDetailsService).loadUserByUsername(VALID_EMAIL);
    }

    @Test
    @DisplayName("TC_GPR_8 autentica il volontario con credenziali corrette")
    void tcGpr8CredenzialiCorrette() {
        when(userDetailsService.loadUserByUsername(VALID_EMAIL))
                .thenReturn(volunteer(VALID_EMAIL, VALID_PASSWORD));

        Authentication authentication = authenticate(VALID_EMAIL, VALID_PASSWORD);

        assertTrue(authentication.isAuthenticated());
        assertEquals(VALID_EMAIL, authentication.getName());
        assertEquals(
                Set.of("ROLE_VOLONTARIO"),
                authentication.getAuthorities().stream()
                        .map(GrantedAuthority::getAuthority)
                        .filter(authority -> authority.startsWith("ROLE_"))
                        .collect(Collectors.toSet()));
        verify(userDetailsService).loadUserByUsername(VALID_EMAIL);
    }

    private Authentication authenticate(String email, String password) {
        return provider.authenticate(
                new UsernamePasswordAuthenticationToken(email, password));
    }

    private void assertValidationError(String email, String password, String expectedErrorCode) {
        LoginInputException exception = assertThrows(
                LoginInputException.class,
                () -> authenticate(email, password));

        assertEquals(expectedErrorCode, exception.getErrorCode());
        verifyNoInteractions(userDetailsService);
    }

    private UserDetails volunteer(String email, String password) {
        return User.withUsername(email)
                .password(passwordEncoder.encode(password))
                .authorities("ROLE_VOLONTARIO")
                .build();
    }
}
