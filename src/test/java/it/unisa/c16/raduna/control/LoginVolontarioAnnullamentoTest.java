package it.unisa.c16.raduna.control;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import it.unisa.c16.raduna.config.SecurityConfiguration;
import it.unisa.c16.raduna.service.LoginInputValidator;
import it.unisa.c16.raduna.service.RegistrazionePubblicoAmministratoreService;
import it.unisa.c16.raduna.service.UtenteUserDetailsService;
import it.unisa.c16.raduna.storage.UtenteDao;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(controllers = AccessoPubblicoAmministratoreControl.class)
@Import({
    SecurityConfiguration.class,
    LoginInputValidator.class,
    UtenteUserDetailsService.class
})
class LoginVolontarioAnnullamentoTest {

    private static final String VOLUNTEER_EMAIL = "mario.rossi@gmail.com";
    private static final String PASSWORD = "Password123!";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UtenteDao utenteDao;

    @MockitoBean
    private RegistrazionePubblicoAmministratoreService registrationService;

    @Test
    @DisplayName("TC_GPR_9 consente di annullare il login tornando alla Home")
    void tcGpr9AnnullamentoLogin() throws Exception {
        mockMvc.perform(get("/login"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Home")))
                .andExpect(unauthenticated());
    }

    @Test
    @DisplayName("TC_GPR_10 mostra un errore tecnico e non autentica")
    void tcGpr10ErroreTecnico() throws Exception {
        when(utenteDao.findCredentialsByEmail(VOLUNTEER_EMAIL))
                .thenThrow(new DataAccessResourceFailureException("database non disponibile"));

        mockMvc.perform(post("/login")
                        .with(csrf())
                        .param("email", VOLUNTEER_EMAIL)
                        .param("password", PASSWORD))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?errore=tecnico"))
                .andExpect(unauthenticated());
    }
}
