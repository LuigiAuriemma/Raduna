package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.domain.CredenzialiUtente;
import it.unisa.c16.raduna.storage.UtenteDao;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@ExtendWith(MockitoExtension.class)
class UtenteUserDetailsServiceTest {

    private static final String EMAIL = "utente@example.test";
    private static final String PASSWORD_HASH = "$2a$10$hash-di-test";

    @Mock
    private UtenteDao utenteDao;

    @InjectMocks
    private UtenteUserDetailsService service;

    @Test
    @DisplayName("TC_GPR8_01 mappa il pubblico amministratore al ruolo corretto")
    void tcGpr8n01PubblicoAmministratoreMappato() {
        when(utenteDao.findCredentialsByEmail(EMAIL))
                .thenReturn(Optional.of(new CredenzialiUtente(
                        EMAIL, PASSWORD_HASH, "PUBBLICO_AMMINISTRATORE")));

        UserDetails user = service.loadUserByUsername(EMAIL);

        assertEquals(EMAIL, user.getUsername());
        assertEquals(PASSWORD_HASH, user.getPassword());
        assertEquals(
                Set.of("ROLE_PUBBLICO_AMMINISTRATORE"),
                user.getAuthorities().stream()
                        .map(GrantedAuthority::getAuthority)
                        .collect(Collectors.toSet()));
    }

    @Test
    @DisplayName("TC_GPR8_02 mappa il volontario al ruolo corretto")
    void tcGpr8n02VolontarioMappato() {
        when(utenteDao.findCredentialsByEmail(EMAIL))
                .thenReturn(Optional.of(
                        new CredenzialiUtente(EMAIL, PASSWORD_HASH, "VOLONTARIO")));

        UserDetails user = service.loadUserByUsername(EMAIL);

        assertEquals(EMAIL, user.getUsername());
        assertEquals(PASSWORD_HASH, user.getPassword());
        assertEquals(
                Set.of("ROLE_VOLONTARIO"),
                user.getAuthorities().stream()
                        .map(GrantedAuthority::getAuthority)
                        .collect(Collectors.toSet()));
    }

    @Test
    @DisplayName("TC_GPR8_03 email assente produce UsernameNotFoundException")
    void tcGpr8n03EmailAssente() {
        when(utenteDao.findCredentialsByEmail(EMAIL)).thenReturn(Optional.empty());

        assertThrows(
                UsernameNotFoundException.class,
                () -> service.loadUserByUsername(EMAIL));
    }

    @Test
    @DisplayName("TC_GPR8_04 tipo utente sconosciuto non riceve un ruolo predefinito")
    void tcGpr8n04TipoUtenteSconosciuto() {
        when(utenteDao.findCredentialsByEmail(EMAIL))
                .thenReturn(Optional.of(
                        new CredenzialiUtente(EMAIL, PASSWORD_HASH, "TIPO_SCONOSCIUTO")));

        assertThrows(
                IllegalStateException.class,
                () -> service.loadUserByUsername(EMAIL));
    }

    @Test
    @DisplayName("TC_GPR8_05 propaga gli errori di accesso ai dati")
    void tcGpr8n05ErroreDaoPropagato() {
        DataAccessResourceFailureException failure =
                new DataAccessResourceFailureException("database non disponibile");
        when(utenteDao.findCredentialsByEmail(EMAIL)).thenThrow(failure);

        assertSame(
                failure,
                assertThrows(
                        DataAccessResourceFailureException.class,
                        () -> service.loadUserByUsername(EMAIL)));
    }

    @Test
    @DisplayName("TC_GPR8_06 il toString non espone l'hash")
    void tcGpr8n06ToStringOscuraHash() {
        CredenzialiUtente credenziali =
                new CredenzialiUtente(EMAIL, PASSWORD_HASH, "VOLONTARIO");

        assertFalse(credenziali.toString().contains(PASSWORD_HASH));
    }
}
