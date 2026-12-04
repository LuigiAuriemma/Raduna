package it.unisa.c16.raduna.control;

import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import it.unisa.c16.raduna.config.SecurityConfiguration;
import it.unisa.c16.raduna.model.VoceScoreboard;
import it.unisa.c16.raduna.service.LoginInputValidator;
import it.unisa.c16.raduna.service.ScoreboardService;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(controllers = ScoreboardControl.class)
@Import({SecurityConfiguration.class, LoginInputValidator.class})
class ScoreboardControlTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ScoreboardService scoreboardService;

    @MockitoBean
    private UserDetailsService userDetailsService;

    @Test
    @DisplayName("Una richiesta anonima viene reindirizzata al login")
    void accessoAnonimoVieneReindirizzatoAlLogin() throws Exception {
        mockMvc.perform(get("/volontario/scoreboard"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));
    }

    @Test
    @DisplayName("Un pubblico amministratore non può accedere alla Scoreboard")
    void accessoPubblicoAmministratoreVieneNegato() throws Exception {
        mockMvc.perform(get("/volontario/scoreboard")
                        .with(user("pa@example.invalid").roles("PUBBLICO_AMMINISTRATORE")))
                .andExpect(status().isForbidden());

        verifyNoInteractions(scoreboardService);
    }

    @Test
    @DisplayName("La classifica popolata mostra dati pubblici e non sensibili")
    void classificaPopolataMostraSoloDatiPubblici() throws Exception {
        final List<VoceScoreboard> classifica = List.of(
                new VoceScoreboard(1, "Ada", "Bianchi", 120),
                new VoceScoreboard(2, "Luca", "Rossi", 0));
        when(scoreboardService.visualizzaScoreboard()).thenReturn(classifica);

        mockMvc.perform(get("/volontario/scoreboard")
                        .with(user("volontario@example.invalid").roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("scoreboard"))
                .andExpect(model().attribute("classifica", classifica))
                .andExpect(content().string(allOf(
                        containsString("Posizione"),
                        containsString("Nome"),
                        containsString("Cognome"),
                        containsString("Punti"),
                        containsString("1"),
                        containsString("Ada"),
                        containsString("Bianchi"),
                        containsString("120"),
                        containsString("2"),
                        containsString("Luca"),
                        containsString("Rossi"),
                        containsString("0"),
                        not(containsString("Nessun volontario presente nella Scoreboard.")),
                        not(containsString("@example.invalid")),
                        not(containsString("391234567890")),
                        not(containsString("Contatto di emergenza")),
                        not(containsString("Telefono")),
                        not(containsString("Categoria")))));

        verify(scoreboardService).visualizzaScoreboard();
    }

    @Test
    @DisplayName("La classifica vuota mostra un messaggio informativo")
    void classificaVuotaMostraMessaggioInformativo() throws Exception {
        when(scoreboardService.visualizzaScoreboard()).thenReturn(List.of());

        mockMvc.perform(get("/volontario/scoreboard")
                        .with(user("volontario@example.invalid").roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("scoreboard"))
                .andExpect(model().attribute("classifica", List.of()))
                .andExpect(content().string(allOf(
                        containsString("role=\"status\""),
                        containsString("Nessun volontario presente nella Scoreboard."),
                        not(containsString("<table")))));

        verify(scoreboardService).visualizzaScoreboard();
    }
}
