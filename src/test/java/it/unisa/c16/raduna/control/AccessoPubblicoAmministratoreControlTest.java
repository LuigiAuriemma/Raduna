package it.unisa.c16.raduna.control;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import it.unisa.c16.raduna.config.SecurityConfiguration;
import it.unisa.c16.raduna.service.RegistrazioneException;
import it.unisa.c16.raduna.service.RegistrazionePubblicoAmministratoreService;
import it.unisa.c16.raduna.service.LoginInputValidator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@WebMvcTest(controllers = AccessoPubblicoAmministratoreControl.class)
@Import({SecurityConfiguration.class, LoginInputValidator.class})
class AccessoPubblicoAmministratoreControlTest {

    private static final String REGISTRATION_URL = "/pubblico-amministratore/registrazione";
    private static final String VALID_EMAIL = "mario.rossi@example.com";
    private static final String VALID_NAME = "Mario";
    private static final String VALID_SURNAME = "Rossi";
    private static final String VALID_PASSWORD = "Password123!";
    private static final String VALID_LICENSE = "LICENZA-DEMO-001";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @MockitoBean
    private RegistrazionePubblicoAmministratoreService service;

    @MockitoBean
    private UserDetailsService userDetailsService;

    @Test
    @DisplayName("TC_GPR7_32 GET pubblico mostra il form con token CSRF")
    void tcGpr7n32GetMostraFormConCsrf() throws Exception {
        mockMvc.perform(get(REGISTRATION_URL))
                .andExpect(status().isOk())
                .andExpect(view().name("registrazione-pubblico-amministratore"))
                .andExpect(model().attributeExists("form"))
                .andExpect(content().string(containsString("name=\"_csrf\"")));
    }

    @Test
    @DisplayName("TC_GPR7_33 POST valido redirige con messaggio flash")
    void tcGpr7n33PostValidoRedirige() throws Exception {
        mockMvc.perform(post(REGISTRATION_URL)
                        .with(csrf())
                        .param("email", VALID_EMAIL)
                        .param("nome", VALID_NAME)
                        .param("cognome", VALID_SURNAME)
                        .param("password", VALID_PASSWORD)
                        .param("codiceLicenza", VALID_LICENSE))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"))
                .andExpect(flash().attribute("messaggio", "Registrazione completata"));

        verify(service).registra(
                VALID_EMAIL, VALID_NAME, VALID_SURNAME, VALID_PASSWORD, VALID_LICENSE);
    }

    @Test
    @DisplayName("TC_GPR7_34 POST senza CSRF restituisce 403")
    void tcGpr7n34PostSenzaCsrfNegato() throws Exception {
        mockMvc.perform(post(REGISTRATION_URL)
                        .param("email", VALID_EMAIL)
                        .param("nome", VALID_NAME)
                        .param("cognome", VALID_SURNAME)
                        .param("password", VALID_PASSWORD)
                        .param("codiceLicenza", VALID_LICENSE))
                .andExpect(status().isForbidden());

        verifyNoInteractions(service);
    }

    @Test
    @DisplayName("TC_GPR7_35 errore service mostra form e svuota password")
    void tcGpr7n35ErroreServiceMostraForm() throws Exception {
        doThrow(new RegistrazioneException("email", "Email già registrata."))
                .when(service)
                .registra(VALID_EMAIL, VALID_NAME, VALID_SURNAME, VALID_PASSWORD, VALID_LICENSE);

        MvcResult result = mockMvc.perform(post(REGISTRATION_URL)
                        .with(csrf())
                        .param("email", VALID_EMAIL)
                        .param("nome", VALID_NAME)
                        .param("cognome", VALID_SURNAME)
                        .param("password", VALID_PASSWORD)
                        .param("codiceLicenza", VALID_LICENSE))
                .andExpect(status().isOk())
                .andExpect(view().name("registrazione-pubblico-amministratore"))
                .andExpect(model().attribute("errore", "Email già registrata."))
                .andExpect(model().attribute("campoErrore", "email"))
                .andReturn();

        RegistrazionePubblicoAmministratoreForm form = assertInstanceOf(
                RegistrazionePubblicoAmministratoreForm.class,
                result.getModelAndView().getModel().get("form"));
        assertEquals("", form.getPassword());
    }

    @Test
    @DisplayName("TC_GPR7_36 pagina protetta usa form login predefinito")
    void tcGpr7n36PaginaProtettaRedirigeAlLogin() throws Exception {
        mockMvc.perform(get("/area-protetta"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));
    }

    @Test
    @DisplayName("TC_GPR7_37 configurazione espone PasswordEncoder BCrypt")
    void tcGpr7n37PasswordEncoderConfiguratoComeBcrypt() {
        assertInstanceOf(BCryptPasswordEncoder.class, passwordEncoder);
    }
}
