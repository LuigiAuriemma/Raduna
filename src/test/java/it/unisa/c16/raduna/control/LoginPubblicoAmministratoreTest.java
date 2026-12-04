package it.unisa.c16.raduna.control;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import it.unisa.c16.raduna.config.SecurityConfiguration;
import it.unisa.c16.raduna.domain.CredenzialiUtente;
import it.unisa.c16.raduna.service.LoginInputValidator;
import it.unisa.c16.raduna.service.RegistrazionePubblicoAmministratoreService;
import it.unisa.c16.raduna.service.UtenteUserDetailsService;
import it.unisa.c16.raduna.storage.UtenteDao;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@WebMvcTest(controllers = AccessoPubblicoAmministratoreControl.class)
@Import({
    SecurityConfiguration.class,
    LoginInputValidator.class,
    UtenteUserDetailsService.class
})
class LoginPubblicoAmministratoreTest {

    private static final String EMAIL = "amministratore@example.test";
    private static final String VOLUNTEER_EMAIL = "volontario@example.test";
    private static final String PASSWORD = "Password123!";
    private static final String LOGIN_URL = "/login";
    private static final String ADMIN_ROLE = "ROLE_PUBBLICO_AMMINISTRATORE";
    private static final String VOLUNTEER_ROLE = "ROLE_VOLONTARIO";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @MockitoBean
    private UtenteDao utenteDao;

    @MockitoBean
    private RegistrazionePubblicoAmministratoreService registrationService;

    private String passwordHash;

    @BeforeEach
    void setUp() {
        passwordHash = passwordEncoder.encode(PASSWORD);
    }

    @Test
    @DisplayName("TC_GPR8_07 GET login anonimo mostra il form con CSRF")
    void tcGpr8n07GetLoginAnonimo() throws Exception {
        mockMvc.perform(get(LOGIN_URL))
                .andExpect(status().isOk())
                .andExpect(view().name("login"))
                .andExpect(content().string(containsString("name=\"email\"")))
                .andExpect(content().string(containsString("name=\"password\"")))
                .andExpect(content().string(containsString("name=\"_csrf\"")));
    }

    @Test
    @DisplayName("TC_GPR8_08 login PA autentica e apre la dashboard")
    void tcGpr8n08LoginPubblicoAmministratore() throws Exception {
        mockCredentials(EMAIL, "PUBBLICO_AMMINISTRATORE");

        MvcResult loginResult = postLogin(EMAIL, PASSWORD)
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/pubblico-amministratore/dashboard"))
                .andExpect(authenticated()
                        .withUsername(EMAIL)
                        .withAuthentication(authentication ->
                                assertOnlyRole(ADMIN_ROLE, authentication)))
                .andReturn();

        MockHttpSession session = (MockHttpSession) loginResult.getRequest().getSession(false);
        assertNotNull(session);
        mockMvc.perform(get("/pubblico-amministratore/dashboard").session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("dashboard-pubblico-amministratore"));
    }

    @Test
    @DisplayName("TC_GPR8_09 login volontario reindirizza alla dashboard del ruolo")
    void tcGpr8n09LoginVolontario() throws Exception {
        mockCredentials(VOLUNTEER_EMAIL, "VOLONTARIO");

        postLogin(VOLUNTEER_EMAIL, PASSWORD)
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/volontario/dashboard"))
                .andExpect(authenticated()
                        .withUsername(VOLUNTEER_EMAIL)
                        .withAuthentication(authentication ->
                                assertOnlyRole(VOLUNTEER_ROLE, authentication)));
    }

    @Test
    @DisplayName("TC_GPR8_10 email inesistente mostra l'errore credenziali")
    void tcGpr8n10EmailInesistente() throws Exception {
        when(utenteDao.findCredentialsByEmail(EMAIL)).thenReturn(Optional.empty());

        postLogin(EMAIL, PASSWORD)
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?errore=credenziali"))
                .andExpect(unauthenticated());
    }

    @Test
    @DisplayName("TC_GPR8_11 password errata mostra lo stesso errore")
    void tcGpr8n11PasswordErrata() throws Exception {
        mockCredentials(EMAIL, "PUBBLICO_AMMINISTRATORE");

        postLogin(EMAIL, "password-errata")
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?errore=credenziali"))
                .andExpect(unauthenticated());
    }

    @Test
    @DisplayName("TC_GPR8_12 email e password vuote mostrano errore credenziali")
    void tcGpr8n12CampiVuoti() throws Exception {
        when(utenteDao.findCredentialsByEmail("")).thenReturn(Optional.empty());

        postLogin("", "")
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?errore=credenziali"))
                .andExpect(unauthenticated());
    }

    @Test
    @DisplayName("TC_GPR8_13 errore DAO mostra l'errore tecnico")
    void tcGpr8n13ErroreDao() throws Exception {
        when(utenteDao.findCredentialsByEmail(EMAIL))
                .thenThrow(new DataAccessResourceFailureException("database non disponibile"));

        postLogin(EMAIL, PASSWORD)
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?errore=tecnico"))
                .andExpect(unauthenticated());
    }

    @Test
    @DisplayName("TC_GPR8_14 errore credenziali non ripopola la password")
    void tcGpr8n14ErroreCredenzialiSenzaPassword() throws Exception {
        MvcResult result = mockMvc.perform(get(LOGIN_URL).param("errore", "credenziali"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Credenziali errate")))
                .andReturn();

        Matcher passwordInput = Pattern.compile("<input[^>]*name=\"password\"[^>]*>")
                .matcher(result.getResponse().getContentAsString());
        assertTrue(passwordInput.find());
        assertFalse(passwordInput.group().contains("value="));
    }

    @Test
    @DisplayName("TC_GPR8_15 errore tecnico mostra un messaggio distinto")
    void tcGpr8n15ErroreTecnicoDistinto() throws Exception {
        mockMvc.perform(get(LOGIN_URL).param("errore", "tecnico"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Riprova più tardi")))
                .andExpect(content().string(not(containsString("Credenziali errate"))));
    }

    @Test
    @DisplayName("TC_GPR8_16 valore errore non previsto non viene mostrato")
    void tcGpr8n16ErroreNonPrevistoIgnorato() throws Exception {
        mockMvc.perform(get(LOGIN_URL).param("errore", "valore-segreto"))
                .andExpect(status().isOk())
                .andExpect(content().string(not(containsString("valore-segreto"))))
                .andExpect(content().string(not(containsString("Credenziali errate"))))
                .andExpect(content().string(not(containsString("Riprova più tardi"))));
    }

    @Test
    @DisplayName("TC_GPR8_17 POST login senza CSRF restituisce 403")
    void tcGpr8n17PostLoginSenzaCsrf() throws Exception {
        mockMvc.perform(post(LOGIN_URL)
                        .param("email", EMAIL)
                        .param("password", PASSWORD))
                .andExpect(status().isForbidden());

        verifyNoInteractions(utenteDao);
    }

    @Test
    @DisplayName("TC_GPR8_18 accesso anonimo alla dashboard PA richiede login")
    void tcGpr8n18DashboardPaRichiedeLogin() throws Exception {
        mockMvc.perform(get("/pubblico-amministratore/dashboard"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl(LOGIN_URL));
    }

    @Test
    @DisplayName("TC_GPR8_19 il volontario non accede alla dashboard PA")
    void tcGpr8n19VolontarioNegatoAllaDashboardPa() throws Exception {
        mockMvc.perform(get("/pubblico-amministratore/dashboard")
                        .with(user(VOLUNTEER_EMAIL).roles("VOLONTARIO")))
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("TC_GPR8_20 il PA non accede alla dashboard volontario")
    void tcGpr8n20PaNegatoAllaDashboardVolontario() throws Exception {
        mockMvc.perform(get("/volontario/dashboard")
                        .with(user(EMAIL).roles("PUBBLICO_AMMINISTRATORE")))
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("TC_GPR8_21 il login ignora la richiesta salvata e reindirizza alla dashboard")
    void tcGpr8n21LoginIgnoraRichiestaSalvata() throws Exception {
        MvcResult protectedResult = mockMvc.perform(get("/area-protetta"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl(LOGIN_URL))
                .andReturn();
        MockHttpSession session =
                (MockHttpSession) protectedResult.getRequest().getSession(false);
        assertNotNull(session);
        mockCredentials(EMAIL, "PUBBLICO_AMMINISTRATORE");

        postLogin(EMAIL, PASSWORD, session)
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/pubblico-amministratore/dashboard"))
                .andExpect(authenticated()
                        .withUsername(EMAIL)
                        .withAuthentication(authentication ->
                                assertOnlyRole(ADMIN_ROLE, authentication)));
    }

    @Test
    @DisplayName("TC_GPR8_22 il login mostra la conferma di registrazione")
    void tcGpr8n22ConfermaRegistrazioneMostrata() throws Exception {
        mockMvc.perform(get(LOGIN_URL).flashAttr("messaggio", "Registrazione completata"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Registrazione completata")));
    }

    @Test
    @DisplayName("TC_GPR8_23 email con spazi esterni consente il login")
    void tcGpr8n23EmailConSpaziEsterni() throws Exception {
        mockCredentials(EMAIL, "PUBBLICO_AMMINISTRATORE");

        postLogin(" " + EMAIL + " ", PASSWORD)
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/pubblico-amministratore/dashboard"))
                .andExpect(authenticated()
                        .withUsername(EMAIL)
                        .withAuthentication(authentication ->
                                assertOnlyRole(ADMIN_ROLE, authentication)));

        verify(utenteDao).findCredentialsByEmail(EMAIL);
    }

    private void mockCredentials(String email, String tipoUtente) {
        when(utenteDao.findCredentialsByEmail(email))
                .thenReturn(Optional.of(
                        new CredenzialiUtente(email, passwordHash, tipoUtente)));
    }

    private void assertOnlyRole(String expectedRole, Authentication authentication) {
        Set<String> roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(authority -> authority.startsWith("ROLE_"))
                .collect(Collectors.toSet());
        assertEquals(Set.of(expectedRole), roles);
    }

    private org.springframework.test.web.servlet.ResultActions postLogin(
            String email,
            String password) throws Exception {
        return postLogin(email, password, null);
    }

    private org.springframework.test.web.servlet.ResultActions postLogin(
            String email,
            String password,
            MockHttpSession session) throws Exception {
        var request = post(LOGIN_URL)
                .with(csrf())
                .param("email", email)
                .param("password", password);
        if (session != null) {
            request.session(session);
        }
        return mockMvc.perform(request);
    }
}
