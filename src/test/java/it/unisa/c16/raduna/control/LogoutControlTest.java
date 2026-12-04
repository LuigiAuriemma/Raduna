package it.unisa.c16.raduna.control;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import it.unisa.c16.raduna.config.SecurityConfiguration;
import it.unisa.c16.raduna.service.LoginInputValidator;
import it.unisa.c16.raduna.service.RegistrazionePubblicoAmministratoreService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(controllers = AccessoPubblicoAmministratoreControl.class)
@Import({SecurityConfiguration.class, LoginInputValidator.class})
class LogoutControlTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RegistrazionePubblicoAmministratoreService registrationService;

    @MockitoBean
    private UserDetailsService userDetailsService;

    @ParameterizedTest
    @ValueSource(strings = {"VOLONTARIO", "PUBBLICO_AMMINISTRATORE"})
    void logoutInvalidateSessionAndRedirects(String role) throws Exception {
        MockHttpSession session = new MockHttpSession();

        mockMvc.perform(post("/logout")
                        .session(session)
                        .with(user("utente@example.test").roles(role))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?logout"));

        assertThrows(IllegalStateException.class, () -> session.getAttribute("test"));
    }

    @Test
    void logoutWithoutCsrfReturnsForbidden() throws Exception {
        mockMvc.perform(post("/logout")
                        .with(user("utente@example.test").roles("VOLONTARIO")))
                .andExpect(status().isForbidden());
    }

    @Test
    void loginDisplaysLogoutConfirmation() throws Exception {
        mockMvc.perform(get("/login").param("logout", ""))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Logout effettuato.")));
    }
}
