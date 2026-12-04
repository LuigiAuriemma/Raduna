package it.unisa.c16.raduna.control;

import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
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
import it.unisa.c16.raduna.model.AvvisoPubblicato;
import it.unisa.c16.raduna.service.LoginInputValidator;
import it.unisa.c16.raduna.service.VisualizzazioneAvvisiService;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Stream;
import org.hamcrest.FeatureMatcher;
import org.hamcrest.Matcher;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.CannotCreateTransactionException;

@WebMvcTest(controllers = VisualizzazioneAvvisiControl.class)
@Import({SecurityConfiguration.class, LoginInputValidator.class})
class VisualizzazioneAvvisiControlTest {

    private static final String PATH = "/volontario/avvisi";
    private static final String EMAIL_VOLONTARIO = "volontario@example.invalid";
    private static final String ERRORE_CARICAMENTO =
            "Non è stato possibile caricare gli avvisi. Riprova più tardi.";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private VisualizzazioneAvvisiService service;

    @MockitoBean
    private UserDetailsService userDetailsService;

    @Test
    @DisplayName("TC_RFGSI3_01: anonimo reindirizzato al login senza chiamare il servizio")
    void accessoAnonimoVieneReindirizzatoAlLogin() throws Exception {
        mockMvc.perform(get(PATH))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));

        verifyNoInteractions(service);
    }

    @Test
    @DisplayName("TC_RFGSI3_02: pubblico amministratore riceve 403 senza chiamare il servizio")
    void accessoPubblicoAmministratoreVieneNegato() throws Exception {
        mockMvc.perform(get(PATH)
                        .with(user("admin@example.invalid")
                                .roles("PUBBLICO_AMMINISTRATORE")))
                .andExpect(status().isForbidden());

        verifyNoInteractions(service);
    }

    @Test
    @DisplayName("TC_RFGSI3_03: volontario visualizza i dati di ogni avviso")
    void volontarioVisualizzaGliAvvisiConTuttiIDati() throws Exception {
        final List<AvvisoPubblicato> avvisi = List.of(
                avviso(
                        "Allerta costiera",
                        "Prestare attenzione alla zona.",
                        LocalDateTime.of(2026, 12, 4, 13, 45),
                        "Costa fittizia",
                        "Meteo",
                        "Ente di prova"),
                avviso(
                        "Viabilità",
                        "Percorso alternativo disponibile.",
                        LocalDateTime.of(2026, 12, 3, 9, 5),
                        "Area collinare",
                        "Trasporti",
                        "Comune fittizio"));
        when(service.visualizzaAvvisi()).thenReturn(avvisi);

        mockMvc.perform(get(PATH)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("avvisi"))
                .andExpect(model().attribute("avvisi", avvisi))
                .andExpect(model().attribute("avvisiDisponibili", true))
                .andExpect(model().attributeDoesNotExist("errore"))
                .andExpect(content().string(nelMain(allOf(
                        containsString("Allerta costiera"),
                        containsString("Prestare attenzione alla zona."),
                        containsString("Costa fittizia"),
                        containsString("Meteo"),
                        containsString("Ente di prova"),
                        containsString("04/12/2026 13:45"),
                        containsString("Viabilità"),
                        containsString("Percorso alternativo disponibile."),
                        containsString("Area collinare"),
                        containsString("Trasporti"),
                        containsString("Comune fittizio"),
                        containsString("03/12/2026 09:05")))));

        verify(service).visualizzaAvvisi();
    }

    @Test
    @DisplayName("TC_RFGSI3_04: mantiene l'ordine del servizio ed evidenzia solo il primo avviso")
    void mantieneOrdineEUnaSolaSchedaInEvidenza() throws Exception {
        when(service.visualizzaAvvisi()).thenReturn(List.of(
                avviso("Primo avviso", "Testo 1", data(), "Emergenza 1",
                        "Categoria 1", "Ente 1"),
                avviso("Secondo avviso", "Testo 2", data(), "Emergenza 2",
                        "Categoria 2", "Ente 2"),
                avviso("Terzo avviso", "Testo 3", data(), "Emergenza 3",
                        "Categoria 3", "Ente 3")));

        final String main = contenutoMain(percorsoPaginaVolontario());

        assertTrue(main.indexOf("Primo avviso") < main.indexOf("Secondo avviso"));
        assertTrue(main.indexOf("Secondo avviso") < main.indexOf("Terzo avviso"));
        assertEquals(1, occurrences(main, "scheda-evidenza"));
        assertTrue(main.indexOf("scheda-evidenza") < main.indexOf("Primo avviso"));
    }

    @Test
    @DisplayName("TC_RFGSI3_05: omette il mittente quando il nome dell'ente è null")
    void ometteEnteNullSenzaMostrareNull() throws Exception {
        when(service.visualizzaAvvisi()).thenReturn(List.of(
                avviso("Avviso senza ente", "Testo fittizio", data(),
                        "Emergenza fittizia", "Categoria fittizia", null)));

        mockMvc.perform(get(PATH)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(content().string(nelMain(allOf(
                        containsString("Avviso senza ente"),
                        not(containsString("Pubblicato da")),
                        not(containsString("null"))))));
    }

    @Test
    @DisplayName("TC_RFGSI3_06: titolo e testo HTML vengono mostrati con escape")
    void contenutiHtmlSonoEscapati() throws Exception {
        final String payload = "<script>alert(1)</script>";
        when(service.visualizzaAvvisi()).thenReturn(List.of(
                avviso(payload, payload, data(), "Emergenza fittizia",
                        "Categoria fittizia", "Ente fittizio")));

        mockMvc.perform(get(PATH)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(content().string(nelMain(allOf(
                        containsString("&lt;script&gt;alert(1)&lt;/script&gt;"),
                        not(containsString(payload))))));
    }

    @Test
    @DisplayName("TC_RFGSI3_07: conserva a capo e lettere accentate nel testo")
    void conservaACapoELettereAccentate() throws Exception {
        final String testo = "Prima riga\nSeconda riga con àèìòù.";
        when(service.visualizzaAvvisi()).thenReturn(List.of(
                avviso("Avviso multilinea", testo, data(), "Emergenza fittizia",
                        "Categoria fittizia", "Ente fittizio")));

        final String main = contenutoMain(percorsoPaginaVolontario());
        final int testoIndex = main.indexOf("Prima riga");
        assertTrue(testoIndex >= 0);
        final int paragrafoInizio = main.lastIndexOf("<p", testoIndex);
        final int paragrafoFine = main.indexOf("</p>", testoIndex);
        assertTrue(paragrafoInizio >= 0);
        assertTrue(paragrafoFine > paragrafoInizio);
        final String paragrafo = main.substring(paragrafoInizio, paragrafoFine);

        assertTrue(paragrafo.contains("whitespace-pre-line"));
        assertTrue(paragrafo.contains(testo));
    }

    @Test
    @DisplayName("TC_RFGSI3_08: elenco vuoto mostra lo stato vuoto senza errore")
    void elencoVuotoMostraStatoVuoto() throws Exception {
        when(service.visualizzaAvvisi()).thenReturn(List.of());

        mockMvc.perform(get(PATH)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(model().attribute("avvisi", List.of()))
                .andExpect(model().attribute("avvisiDisponibili", true))
                .andExpect(model().attributeDoesNotExist("errore"))
                .andExpect(content().string(nelMain(allOf(
                        containsString("stato-vuoto"),
                        containsString("Nessun avviso al momento."),
                        not(containsString("messaggio-errore"))))));
    }

    @ParameterizedTest
    @MethodSource("erroriCaricamento")
    @DisplayName("TC_RFGSI3_09: errore dati o transazione non mostra falsi risultati")
    void erroreCaricamentoNonMostraStatoVuoto(final RuntimeException errore)
            throws Exception {
        when(service.visualizzaAvvisi()).thenThrow(errore);

        mockMvc.perform(get(PATH)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(model().attribute("avvisi", List.of()))
                .andExpect(model().attribute("avvisiDisponibili", false))
                .andExpect(model().attribute("errore", ERRORE_CARICAMENTO))
                .andExpect(content().string(nelMain(allOf(
                        containsString(ERRORE_CARICAMENTO),
                        not(containsString("stato-vuoto")),
                        not(containsString("errore fittizio"))))));
    }

    @Test
    @DisplayName("TC_RFGSI3_10: menu avvisi attivo e nascosto sui viewport piccoli")
    void menuAvvisiHaVoceAttivaConClasseResponsive() throws Exception {
        when(service.visualizzaAvvisi()).thenReturn(List.of());
        final String html = percorsoPaginaVolontario();
        final String href = "href=\"" + PATH + "\" aria-current=\"page\"";
        final int hrefIndex = html.indexOf(href);
        final int itemStart = html.lastIndexOf("<li", hrefIndex);
        final int itemEnd = html.indexOf("</li>", hrefIndex);

        assertTrue(hrefIndex >= 0);
        assertTrue(itemStart >= 0);
        assertTrue(itemEnd > itemStart);
        assertTrue(html.substring(itemStart, itemEnd).contains("max-md:hidden"));
    }

    @Test
    @DisplayName("TC_RFGSI3_11: main non contiene moduli né comandi di modifica")
    void mainNonContieneModuliNeComandiDiModifica() throws Exception {
        when(service.visualizzaAvvisi()).thenReturn(List.of(
                avviso("Avviso", "Testo", data(), "Emergenza", "Categoria", "Ente")));
        final String main = contenutoMain(percorsoPaginaVolontario());

        assertFalse(main.matches(
                "(?s).*<\\s*(form|button|input|select|textarea)\\b.*"));
        assertFalse(main.contains("method=\"post\""));
        assertFalse(main.contains("/modifica"));
        assertFalse(main.contains("/elimina"));
        assertFalse(main.contains("/aggiorna"));
        assertFalse(main.contains("/pubblica"));
    }

    private static Stream<Arguments> erroriCaricamento() {
        return Stream.of(
                Arguments.of(new DataAccessResourceFailureException("errore fittizio")),
                Arguments.of(new CannotCreateTransactionException("errore fittizio")));
    }

    private String percorsoPaginaVolontario() throws Exception {
        return mockMvc.perform(get(PATH)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();
    }

    private AvvisoPubblicato avviso(
            final String titolo,
            final String testo,
            final LocalDateTime dataPubblicazione,
            final String nomeEmergenza,
            final String nomeCategoria,
            final String nomeEnte) {
        return new AvvisoPubblicato(
                titolo, testo, dataPubblicazione, nomeEmergenza, nomeCategoria, nomeEnte);
    }

    private LocalDateTime data() {
        return LocalDateTime.of(2026, 12, 4, 13, 45);
    }

    private String contenutoMain(final String html) {
        final int inizioMain = html.indexOf("<main");
        final int fineMain = html.indexOf("</main>", inizioMain);
        if (inizioMain < 0 || fineMain < 0) {
            throw new AssertionError("Elemento main assente nella pagina.");
        }
        return html.substring(inizioMain, fineMain);
    }

    private Matcher<String> nelMain(final Matcher<String> matcher) {
        return new FeatureMatcher<>(matcher, "contenuto di main", "main") {
            @Override
            protected String featureValueOf(final String html) {
                return contenutoMain(html);
            }
        };
    }

    private int occurrences(final String text, final String value) {
        return (text.length() - text.replace(value, "").length()) / value.length();
    }
}
