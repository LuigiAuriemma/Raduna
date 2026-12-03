package it.unisa.c16.raduna.control;

import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import it.unisa.c16.raduna.config.SecurityConfiguration;
import it.unisa.c16.raduna.model.EmergenzaAttivaConNeed;
import it.unisa.c16.raduna.model.NeedAperto;
import it.unisa.c16.raduna.service.LoginInputValidator;
import it.unisa.c16.raduna.service.VisualizzazioneEmergenzeAttiveService;
import java.time.LocalDate;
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

@WebMvcTest(controllers = VisualizzazioneEmergenzeAttiveControl.class)
@Import({SecurityConfiguration.class, LoginInputValidator.class})
class VisualizzazioneEmergenzeAttiveControlTest {

    private static final String PATH = "/volontario/emergenze-attive";
    private static final String EMAIL_VOLONTARIO = "volontario@example.invalid";
    private static final String INDIRIZZO_PRIMO_NEED =
            "Via Esempio 12, 00000 Localita Need";
    private static final String INDIRIZZO_SECONDO_NEED =
            "Via Secondaria 5, 00001 Frazione Need";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private VisualizzazioneEmergenzeAttiveService service;

    @MockitoBean
    private UserDetailsService userDetailsService;

    @Test
    @DisplayName("Una richiesta anonima viene reindirizzata al login")
    void accessoAnonimoVieneReindirizzatoAlLogin() throws Exception {
        mockMvc.perform(get(PATH))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));

        verifyNoInteractions(service);
    }

    @Test
    @DisplayName("Un pubblico amministratore non può visualizzare le emergenze attive")
    void accessoPubblicoAmministratoreVieneNegato() throws Exception {
        mockMvc.perform(get(PATH)
                        .with(user("admin@example.invalid")
                                .roles("PUBBLICO_AMMINISTRATORE")))
                .andExpect(status().isForbidden());

        verifyNoInteractions(service);
    }

    @Test
    @DisplayName("Il volontario visualizza emergenze e Need aperti")
    void volontarioVisualizzaEmergenzeAttiveENeedAperti() throws Exception {
        final List<EmergenzaAttivaConNeed> emergenze = List.of(
                new EmergenzaAttivaConNeed(
                        10L,
                        "Alluvione costiera",
                        "Costa",
                        LocalDate.of(2026, 12, 1),
                        "Alluvione",
                        "attiva",
                        List.of(
                                new NeedAperto(
                                        101L,
                                        "Rimozione detriti",
                                        "Liberare la strada.",
                                        INDIRIZZO_PRIMO_NEED,
                                        "alta",
                                        4,
                                        2,
                                        "aperto"),
                                new NeedAperto(
                                        102L,
                                        "Supporto logistico",
                                        "Distribuire i materiali.",
                                        INDIRIZZO_SECONDO_NEED,
                                        "media",
                                        5,
                                        1,
                                        "aperto"))),
                new EmergenzaAttivaConNeed(
                        20L,
                        "Frana interna",
                        "Area collinare",
                        LocalDate.of(2026, 12, 2),
                        "Frana",
                        "attiva",
                        List.of()));
        when(service.visualizzaEmergenzeAttive()).thenReturn(emergenze);

        final String html = mockMvc.perform(get(PATH)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("emergenze-attive"))
                .andExpect(model().attribute("emergenze", emergenze))
                .andExpect(model().attribute("emergenzeDisponibili", true))
                .andExpect(content().string(allOf(
                        containsString("Torna alla dashboard"),
                        containsString("/volontario/dashboard"),
                        containsString("Alluvione costiera"),
                        containsString("Costa"),
                        containsString("2026-12-01"),
                        containsString("Alluvione"),
                        containsString("Rimozione detriti"),
                        containsString("Liberare la strada."),
                        containsString(INDIRIZZO_PRIMO_NEED),
                        containsString(INDIRIZZO_SECONDO_NEED),
                        containsString("2 / 4"),
                        containsString("Supporto logistico"),
                        containsString("Distribuire i materiali."),
                        containsString("1 / 5"),
                        containsString("Frana interna"),
                        containsString(
                                "Nessun Need aperto al momento per questa emergenza."),
                        not(containsString("Positano")),
                        not(containsString("null")))))
                .andReturn()
                .getResponse()
                .getContentAsString();
        assertEquals(1, contaOccorrenze(html, INDIRIZZO_PRIMO_NEED));
        assertEquals(1, contaOccorrenze(html, INDIRIZZO_SECONDO_NEED));
        assertEquals(1, contaOccorrenze(html, "00000"));
        assertEquals(1, contaOccorrenze(html, "00001"));

        verify(service).visualizzaEmergenzeAttive();
    }

    @Test
    @DisplayName("Mostra lo stato vuoto quando non ci sono emergenze attive")
    void nessunaEmergenzaAttivaMostraMessaggioInformativo() throws Exception {
        when(service.visualizzaEmergenzeAttive()).thenReturn(List.of());

        mockMvc.perform(get(PATH)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("emergenze-attive"))
                .andExpect(model().attribute("emergenze", List.of()))
                .andExpect(model().attribute("emergenzeDisponibili", true))
                .andExpect(content().string(allOf(
                        containsString("role=\"status\""),
                        containsString("Nessuna emergenza attiva al momento."))));

        verify(service).visualizzaEmergenzeAttive();
    }

    @Test
    @DisplayName("Mostra un errore e non un falso stato vuoto se il DB non è disponibile")
    void erroreDatabaseNonVieneMostratoComeListaVuota() throws Exception {
        when(service.visualizzaEmergenzeAttive())
                .thenThrow(new DataAccessResourceFailureException("Errore di test"));

        mockMvc.perform(get(PATH)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("emergenze-attive"))
                .andExpect(model().attribute("emergenze", List.of()))
                .andExpect(model().attribute("emergenzeDisponibili", false))
                .andExpect(content().string(allOf(
                        containsString("role=\"alert\""),
                        containsString(
                                "Errore durante il recupero delle emergenze attive. "
                                        + "Riprova più tardi."),
                        not(containsString("Nessuna emergenza attiva al momento.")))));

        verify(service).visualizzaEmergenzeAttive();
    }

    private int contaOccorrenze(final String testo, final String valore) {
        return (testo.length() - testo.replace(valore, "").length()) / valore.length();
    }
}
