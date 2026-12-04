package it.unisa.c16.raduna.control;

import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import it.unisa.c16.raduna.config.SecurityConfiguration;
import it.unisa.c16.raduna.model.VoceScoreboard;
import it.unisa.c16.raduna.service.FiltroScoreboardException;
import it.unisa.c16.raduna.service.LoginInputValidator;
import it.unisa.c16.raduna.service.ScoreboardService;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(controllers = ScoreboardControl.class)
@Import({SecurityConfiguration.class, LoginInputValidator.class})
class ScoreboardFiltraggioControlTest {

    private static final String SCOREBOARD_URL = "/volontario/scoreboard";
    private static final String FILTER_URL = SCOREBOARD_URL + "/filtro";
    private static final List<String> CATEGORIE = List.of("Alluvione", "Terremoto");
    private static final List<VoceScoreboard> CLASSIFICA_GENERALE = List.of(
            new VoceScoreboard(1, "Ada", "Bianchi", 80),
            new VoceScoreboard(2, "Luca", "Rossi", 40));

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ScoreboardService scoreboardService;

    @MockitoBean
    private UserDetailsService userDetailsService;

    @Test
    @DisplayName("Un utente anonimo non accede al filtro Scoreboard")
    void accessoAnonimoAlFiltroVieneReindirizzatoAlLogin() throws Exception {
        mockMvc.perform(get(FILTER_URL))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));

        verifyNoInteractions(scoreboardService);
    }

    @Test
    @DisplayName("Un pubblico amministratore non accede al filtro Scoreboard")
    void accessoPubblicoAmministratoreAlFiltroVieneNegato() throws Exception {
        mockMvc.perform(get(FILTER_URL)
                        .with(user("pa@example.invalid").roles("PUBBLICO_AMMINISTRATORE")))
                .andExpect(status().isForbidden());

        verifyNoInteractions(scoreboardService);
    }

    @Test
    @DisplayName("L'apertura del filtro carica e mostra le categorie disponibili")
    void aperturaFiltroMostraCategorieDisponibili() throws Exception {
        when(scoreboardService.visualizzaScoreboard()).thenReturn(CLASSIFICA_GENERALE);
        when(scoreboardService.categorieDisponibili()).thenReturn(CATEGORIE);

        mockMvc.perform(get(SCOREBOARD_URL)
                        .param("mostraFiltro", "true")
                        .with(user("volontario@example.invalid").roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("scoreboard"))
                .andExpect(model().attribute("mostraFiltro", true))
                .andExpect(content().string(allOf(
                        containsString(
                                "<label class=\"etichetta\" for=\"categoria\">Categoria</label>"),
                        containsString("Alluvione"),
                        containsString("Terremoto"),
                        containsString("value=\"Conferma\">Conferma</button>"),
                        containsString("value=\"Annulla\" formnovalidate>Annulla</button>"))));

        verify(scoreboardService).visualizzaScoreboard();
        verify(scoreboardService).categorieDisponibili();
    }

    @Test
    @DisplayName("TC_GS_1_1 - Annulla chiude il modulo e mantiene la classifica generale")
    void tcGs1n1AnnullaChiudeModuloEMantieneClassificaGenerale() throws Exception {
        when(scoreboardService.visualizzaScoreboard()).thenReturn(CLASSIFICA_GENERALE);

        mockMvc.perform(get(FILTER_URL)
                        .param("azione", "Annulla")
                        .with(user("volontario@example.invalid").roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("scoreboard"))
                .andExpect(model().attribute("filtroAttivo", false))
                .andExpect(content().string(allOf(
                        containsString("Ada"),
                        containsString("Luca"),
                        containsString("Filtra Scoreboard"),
                        not(containsString("Categoria")),
                        not(containsString("Rimuovi filtro")))));

        verify(scoreboardService).visualizzaScoreboard();
        verifyNoMoreInteractions(scoreboardService);
    }

    @Test
    @DisplayName("TC_GS_1_2 - La categoria mancante evidenzia il campo e mantiene la classifica")
    void tcGs1n2CategoriaMancanteMostraErroreEMantieneClassifica() throws Exception {
        when(scoreboardService.filtraScoreboardPerCategoria(""))
                .thenThrow(new FiltroScoreboardException("Seleziona una categoria."));
        when(scoreboardService.visualizzaScoreboard()).thenReturn(CLASSIFICA_GENERALE);
        when(scoreboardService.categorieDisponibili()).thenReturn(CATEGORIE);

        mockMvc.perform(get(FILTER_URL)
                        .param("azione", "Conferma")
                        .param("categoria", "")
                        .with(user("volontario@example.invalid").roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(model().attribute("mostraFiltro", true))
                .andExpect(model().attribute("filtroAttivo", false))
                .andExpect(content().string(allOf(
                        containsString("Ada"),
                        containsString("Categoria"),
                        containsString("class=\"campo is-invalid\""),
                        containsString("aria-invalid=\"true\""),
                        containsString("role=\"alert\""),
                        containsString("Seleziona una categoria."))));

        verify(scoreboardService).visualizzaScoreboard();
        verify(scoreboardService).categorieDisponibili();
    }

    @Test
    @DisplayName("TC_GS_1_2 - Una categoria inesistente viene rifiutata")
    void tcGs1n2CategoriaInesistenteMostraErroreEMantieneClassifica() throws Exception {
        when(scoreboardService.filtraScoreboardPerCategoria("Atlantide"))
                .thenThrow(new FiltroScoreboardException(
                        "La categoria selezionata non è valida."));
        when(scoreboardService.visualizzaScoreboard()).thenReturn(CLASSIFICA_GENERALE);
        when(scoreboardService.categorieDisponibili()).thenReturn(CATEGORIE);

        mockMvc.perform(get(FILTER_URL)
                        .param("azione", "Conferma")
                        .param("categoria", "Atlantide")
                        .with(user("volontario@example.invalid").roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(model().attribute("mostraFiltro", true))
                .andExpect(model().attribute("filtroAttivo", false))
                .andExpect(content().string(allOf(
                        containsString("Ada"),
                        containsString("class=\"campo is-invalid\""),
                        containsString("aria-invalid=\"true\""),
                        containsString("La categoria selezionata non è valida."))));
    }

    @Test
    @DisplayName("TC_GS_1_3 - Un errore del filtro mostra un alert e mantiene la classifica generale")
    void tcGs1n3ErroreFiltroMantieneClassificaGenerale() throws Exception {
        when(scoreboardService.filtraScoreboardPerCategoria("Incidente industriale"))
                .thenThrow(new DataAccessResourceFailureException("database non disponibile"));
        when(scoreboardService.visualizzaScoreboard()).thenReturn(CLASSIFICA_GENERALE);

        mockMvc.perform(get(FILTER_URL)
                        .param("azione", "Conferma")
                        .param("categoria", "Incidente industriale")
                        .with(user("volontario@example.invalid").roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(model().attribute("filtroAttivo", false))
                .andExpect(content().string(allOf(
                        containsString("role=\"alert\""),
                        containsString("Errore durante il recupero dei punteggi."),
                        containsString("Ada"),
                        containsString("Luca"),
                        not(containsString("Rimuovi filtro")))));

        verify(scoreboardService).visualizzaScoreboard();
        verify(scoreboardService)
                .filtraScoreboardPerCategoria("Incidente industriale");
    }

    @Test
    @DisplayName("TC_GS_1_3 - Se fallisce anche la classifica generale non appare un falso stato vuoto")
    void tcGs1n3ErroreGeneraleNonMostraFalsoStatoVuoto() throws Exception {
        when(scoreboardService.filtraScoreboardPerCategoria("Incidente industriale"))
                .thenThrow(new DataAccessResourceFailureException("filtro non disponibile"));
        when(scoreboardService.visualizzaScoreboard())
                .thenThrow(new DataAccessResourceFailureException("classifica non disponibile"));

        mockMvc.perform(get(FILTER_URL)
                        .param("azione", "Conferma")
                        .param("categoria", "Incidente industriale")
                        .with(user("volontario@example.invalid").roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(model().attribute("classificaDisponibile", false))
                .andExpect(content().string(allOf(
                        containsString("role=\"alert\""),
                        containsString("Anche la classifica generale non è disponibile."),
                        not(containsString("Nessun volontario presente nella Scoreboard.")),
                        not(containsString(
                                "Nessun volontario visibile ha ancora accumulato punti")),
                        not(containsString("<table")))));

        verify(scoreboardService).visualizzaScoreboard();
    }

    @Test
    @DisplayName("TC_GS_1_4 - Una categoria senza punteggi mostra lo stato vuoto filtrato")
    void tcGs1n4CategoriaSenzaPunteggiMostraStatoVuoto() throws Exception {
        when(scoreboardService.filtraScoreboardPerCategoria("Alluvione"))
                .thenReturn(List.of());

        mockMvc.perform(get(FILTER_URL)
                        .param("azione", "Conferma")
                        .param("categoria", "Alluvione")
                        .with(user("volontario@example.invalid").roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(model().attribute("filtroAttivo", true))
                .andExpect(content().string(allOf(
                        containsString("role=\"status\""),
                        containsString(
                                "Nessun volontario visibile ha ancora accumulato punti"),
                        containsString("Rimuovi filtro"),
                        not(containsString("<table")),
                        not(containsString("Nessun volontario presente nella Scoreboard.")))));

        verify(scoreboardService).filtraScoreboardPerCategoria("Alluvione");
    }

    @Test
    @DisplayName("TC_GS_1_5 - La categoria con punteggi mostra la classifica filtrata")
    void tcGs1n5CategoriaConPunteggiMostraClassificaFiltrata() throws Exception {
        final List<VoceScoreboard> classifica = List.of(
                new VoceScoreboard(1, "Ada", "Bianchi", 80),
                new VoceScoreboard(2, "Luca", "Rossi", 40));
        when(scoreboardService.filtraScoreboardPerCategoria("Terremoto"))
                .thenReturn(classifica);

        final String html = mockMvc.perform(get(FILTER_URL)
                        .param("azione", "Conferma")
                        .param("categoria", "Terremoto")
                        .with(user("volontario@example.invalid").roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("scoreboard"))
                .andExpect(model().attribute("classifica", classifica))
                .andExpect(model().attribute("categoriaSelezionata", "Terremoto"))
                .andExpect(content().string(allOf(
                        containsString("Posizione"),
                        containsString("Nome"),
                        containsString("Cognome"),
                        containsString("Punti"),
                        containsString("Ada"),
                        containsString("Bianchi"),
                        containsString("80"),
                        containsString("Luca"),
                        containsString("Rossi"),
                        containsString("40"),
                        containsString("Categoria: Terremoto"),
                        containsString("Rimuovi filtro"),
                        not(containsString("@example.invalid")),
                        not(containsString("390000000000")),
                        not(containsString("Contatto di emergenza")),
                        not(containsString("Telefono")))))
                .andReturn()
                .getResponse()
                .getContentAsString();

        assertTrue(html.indexOf("Ada") < html.indexOf("Luca"));
        verify(scoreboardService).filtraScoreboardPerCategoria("Terremoto");
    }
}
