package it.unisa.c16.raduna.control;

import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import it.unisa.c16.raduna.config.SecurityConfiguration;
import it.unisa.c16.raduna.model.EmergenzaAttiva;
import it.unisa.c16.raduna.service.LoginInputValidator;
import it.unisa.c16.raduna.service.PubblicazioneAvvisoException;
import it.unisa.c16.raduna.service.PubblicazioneAvvisoService;
import it.unisa.c16.raduna.service.PubblicazioneAvvisoService.AvvisoPubblicazioneFormData;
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
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.RequestPostProcessor;
import org.springframework.transaction.CannotCreateTransactionException;

@WebMvcTest(controllers = AvvisiControl.class)
@Import({SecurityConfiguration.class, LoginInputValidator.class})
class AvvisiControlTest {

    private static final String PATH = "/pubblico-amministratore/avvisi/nuovo";
    private static final String EMAIL_ADMIN = "admin@example.invalid";
    private static final String EMAIL_ALTERNATIVA = "altro@example.invalid";
    private static final String M1 = "Avviso pubblicato correttamente.";
    private static final String M3 =
            "L'emergenza selezionata non è attiva o non è gestita dal tuo ente.";
    private static final String M4 = "Il titolo deve contenere da 2 a 45 caratteri.";
    private static final String M5 = "Il testo deve contenere da 1 a 1000 caratteri.";
    private static final String M6 =
            "Non è stato possibile caricare le emergenze. Riprova più tardi.";
    private static final String M7 =
            "Non è stato possibile pubblicare l'avviso. I dati inseriti sono conservati; "
                    + "riprova.";
    private static final String TITOLO = "Avviso di prova";
    private static final String TESTO = "Informazione di prova.";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PubblicazioneAvvisoService service;

    @MockitoBean
    private UserDetailsService userDetailsService;

    @Test
    @DisplayName("TC_RFGSI2_01: GET anonimo reindirizzato al login")
    void getAnonimoVieneReindirizzatoAlLogin() throws Exception {
        mockMvc.perform(get(PATH))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));

        verifyNoInteractions(service);
    }

    @Test
    @DisplayName("TC_RFGSI2_02: GET del volontario negato")
    void getVolontarioVieneNegato() throws Exception {
        mockMvc.perform(get(PATH).with(user("volontario@example.invalid").roles("VOLONTARIO")))
                .andExpect(status().isForbidden());

        verifyNoInteractions(service);
    }

    @Test
    @DisplayName("TC_RFGSI2_03: POST anonimo con CSRF reindirizzato al login")
    void postAnonimoVieneReindirizzatoAlLogin() throws Exception {
        mockMvc.perform(post(PATH).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));

        verifyNoInteractions(service);
    }

    @Test
    @DisplayName("TC_RFGSI2_04: POST del volontario con CSRF negato")
    void postVolontarioVieneNegato() throws Exception {
        mockMvc.perform(post(PATH)
                        .with(user("volontario@example.invalid").roles("VOLONTARIO"))
                        .with(csrf()))
                .andExpect(status().isForbidden());

        verifyNoInteractions(service);
    }

    @Test
    @DisplayName("TC_RFGSI2_05: POST dell'amministratore senza CSRF negato")
    void postAmministratoreSenzaCsrfVieneNegato() throws Exception {
        mockMvc.perform(post(PATH).with(user(EMAIL_ADMIN).roles("PUBBLICO_AMMINISTRATORE")))
                .andExpect(status().isForbidden());

        verifyNoInteractions(service);
    }

    @Test
    @DisplayName("TC_RFGSI2_06: GET con emergenze mostra il modulo vuoto e il token CSRF")
    void getConEmergenzeMostraModuloVuoto() throws Exception {
        when(service.emergenzeAttive(EMAIL_ADMIN))
                .thenReturn(List.of(new EmergenzaAttiva(7L, "Emergenza di prova")));

        final String html = mockMvc.perform(get(PATH).with(admin()))
                .andExpect(status().isOk())
                .andExpect(view().name("pubblicazione-avviso"))
                .andExpect(content().string(allOf(
                        containsString("Emergenza di prova"),
                        containsString("name=\"_csrf\""),
                        containsString("id=\"idEmergenza\""),
                        containsString("value=\"\" selected=\"selected\""),
                        containsString("id=\"titolo\""),
                        containsString("id=\"testo\""))))
                .andReturn()
                .getResponse()
                .getContentAsString();

        assertTrue(tagById(html, "titolo").contains("value=\"\""));
        final int testoId = html.indexOf("id=\"testo\"");
        final int aperturaTesto = html.indexOf(">", testoId);
        assertEquals(aperturaTesto + 1, html.indexOf("</textarea>", aperturaTesto));

        verify(service).emergenzeAttive(EMAIL_ADMIN);
    }

    @Test
    @DisplayName("TC_RFGSI2_07: GET senza emergenze mostra lo stato vuoto senza modulo")
    void getSenzaEmergenzeMostraStatoVuoto() throws Exception {
        when(service.emergenzeAttive(EMAIL_ADMIN)).thenReturn(List.of());

        mockMvc.perform(get(PATH).with(admin()))
                .andExpect(status().isOk())
                .andExpect(view().name("pubblicazione-avviso"))
                .andExpect(content().string(nelMain(allOf(
                        containsString("stato-vuoto"),
                        containsString("/pubblico-amministratore/emergenze/nuova"),
                        not(containsString("<form")),
                        not(containsString("id=\"idEmergenza\""))))));
    }

    @ParameterizedTest
    @MethodSource("erroriCaricamento")
    @DisplayName("TC_RFGSI2_08: errore dati o transazione nel GET mostra M6 senza falsi stati")
    void getConErroreCaricamentoMostraMessaggioTecnico(
            final RuntimeException errore) throws Exception {
        when(service.emergenzeAttive(EMAIL_ADMIN)).thenThrow(errore);

        mockMvc.perform(get(PATH).with(admin()))
                .andExpect(status().isOk())
                .andExpect(view().name("pubblicazione-avviso"))
                .andExpect(content().string(nelMain(allOf(
                        containsString(M6),
                        not(containsString("<form")),
                        not(containsString("stato-vuoto"))))));
    }

    @Test
    @DisplayName("TC_RFGSI2_09: POST valido pubblica e reindirizza con M1")
    void postValidoPubblicaEReindirizzaConConferma() throws Exception {
        mockMvc.perform(post(PATH)
                        .with(admin())
                        .with(csrf())
                        .param("idEmergenza", "7")
                        .param("titolo", TITOLO)
                        .param("testo", TESTO))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl(PATH))
                .andExpect(flash().attribute("messaggio", M1));

        verify(service).pubblica(
                EMAIL_ADMIN, new AvvisoPubblicazioneFormData("7", TITOLO, TESTO));
    }

    @Test
    @DisplayName("TC_RFGSI2_10: il parametro email del POST viene ignorato")
    void postIgnoraEmailIndicataNelParametro() throws Exception {
        mockMvc.perform(post(PATH)
                        .with(admin())
                        .with(csrf())
                        .param("email", EMAIL_ALTERNATIVA)
                        .param("idEmergenza", "7")
                        .param("titolo", TITOLO)
                        .param("testo", TESTO))
                .andExpect(status().is3xxRedirection());

        verify(service).pubblica(
                EMAIL_ADMIN, new AvvisoPubblicazioneFormData("7", TITOLO, TESTO));
    }

    @Test
    @DisplayName("TC_RFGSI2_11: GET dopo il redirect mostra M1 senza ripubblicare")
    void getDopoRedirectMostraMessaggioSenzaRipubblicare() throws Exception {
        when(service.emergenzeAttive(EMAIL_ADMIN))
                .thenReturn(List.of(new EmergenzaAttiva(7L, "Emergenza di prova")));

        mockMvc.perform(get(PATH).with(admin()).flashAttr("messaggio", M1))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString(M1)))
                .andExpect(content().string(containsString("value=\"\"")))
                .andExpect(content().string(not(containsString(TITOLO))));

        verify(service, never()).pubblica(
                eq(EMAIL_ADMIN), any(AvvisoPubblicazioneFormData.class));
    }

    @ParameterizedTest
    @MethodSource("erroriDiCampo")
    @DisplayName("TC_RFGSI2_12: errore su ciascun campo è associato solo al campo errato")
    void erroreDiValidazioneRestaAssociatoAlCampo(
            final String campo,
            final String messaggio) throws Exception {
        when(service.emergenzeAttive(EMAIL_ADMIN))
                .thenReturn(List.of(new EmergenzaAttiva(7L, "Emergenza di prova")));
        whenPubblicazioneFallisce(campo, messaggio);

        final String html = mockMvc.perform(post(PATH)
                        .with(admin())
                        .with(csrf())
                        .param("idEmergenza", "7")
                        .param("titolo", TITOLO)
                        .param("testo", TESTO))
                .andExpect(status().isOk())
                .andExpect(view().name("pubblicazione-avviso"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        final String contenutoMain = main(html);
        assertEquals(1, occurrences(contenutoMain, "is-invalid"));
        assertEquals(1, occurrences(contenutoMain, "aria-invalid="));
        assertEquals(1, occurrences(contenutoMain, "aria-describedby=\""));
        final int campoId = contenutoMain.indexOf("id=\"" + campo + "\"");
        final int inizioTag = contenutoMain.lastIndexOf("<", campoId);
        final int fineTag = contenutoMain.indexOf(">", campoId);
        final String tagCampo = contenutoMain.substring(inizioTag, fineTag + 1);
        assertTrue(tagCampo.contains("is-invalid"));
        assertTrue(tagCampo.contains("aria-invalid=\"true\""));
        assertTrue(tagCampo.contains("aria-describedby=\"" + campo + "-errore\""));
        assertTrue(contenutoMain.contains("id=\"" + campo + "-errore\""));
        assertTrue(contenutoMain.contains(escapato(messaggio)));
        assertTrue(contenutoMain.contains("value=\"7\" selected=\"selected\""));
        assertTrue(contenutoMain.contains(TITOLO));
        assertTrue(contenutoMain.contains(TESTO));
    }

    @ParameterizedTest
    @MethodSource("erroriTecnici")
    @DisplayName("TC_RFGSI2_13: errore nel salvataggio mostra M7 e conserva i dati")
    void erroreTecnicoNelSalvataggioConservaDati(final RuntimeException errore)
            throws Exception {
        when(service.emergenzeAttive(EMAIL_ADMIN))
                .thenReturn(List.of(new EmergenzaAttiva(7L, "Emergenza di prova")));
        doThrow(errore).when(service).pubblica(
                EMAIL_ADMIN, new AvvisoPubblicazioneFormData("7", TITOLO, TESTO));

        mockMvc.perform(post(PATH)
                        .with(admin())
                        .with(csrf())
                        .param("idEmergenza", "7")
                        .param("titolo", TITOLO)
                        .param("testo", TESTO))
                .andExpect(status().isOk())
                .andExpect(content().string(nelMain(allOf(
                        containsString(escapato(M7)),
                        containsString(TITOLO),
                        containsString(TESTO),
                        containsString("value=\"7\" selected=\"selected\"")))));
    }

    @Test
    @DisplayName("TC_RFGSI2_14: errore di ricaricamento non sostituisce la validazione")
    void erroreRicaricamentoDopoValidazioneMantieneErroreOriginale() throws Exception {
        when(service.emergenzeAttive(EMAIL_ADMIN))
                .thenThrow(new DataAccessResourceFailureException("database"));
        doThrow(new PubblicazioneAvvisoException("titolo", M4))
                .when(service).pubblica(
                        EMAIL_ADMIN, new AvvisoPubblicazioneFormData("7", TITOLO, TESTO));

        mockMvc.perform(post(PATH)
                        .with(admin())
                        .with(csrf())
                        .param("idEmergenza", "7")
                        .param("titolo", TITOLO)
                        .param("testo", TESTO))
                .andExpect(status().isOk())
                .andExpect(content().string(nelMain(allOf(
                        containsString(M4),
                        containsString(TITOLO),
                        containsString(TESTO),
                        not(containsString(M6)),
                        not(containsString("stato-vuoto"))))));
    }

    @Test
    @DisplayName("TC_RFGSI2_15: emergenza chiusa conserva il modulo e i valori")
    void emergenzaChiusaConservaModuloEValori() throws Exception {
        when(service.emergenzeAttive(EMAIL_ADMIN)).thenReturn(List.of());
        doThrow(new PubblicazioneAvvisoException("idEmergenza", M3))
                .when(service).pubblica(
                        EMAIL_ADMIN, new AvvisoPubblicazioneFormData("7", TITOLO, TESTO));

        mockMvc.perform(post(PATH)
                        .with(admin())
                        .with(csrf())
                        .param("idEmergenza", "7")
                        .param("titolo", TITOLO)
                        .param("testo", TESTO))
                .andExpect(status().isOk())
                .andExpect(content().string(nelMain(allOf(
                        containsString(escapato(M3)),
                        containsString("<form"),
                        containsString("value=\"7\" selected=\"selected\""),
                        containsString(TITOLO),
                        containsString(TESTO),
                        not(containsString("stato-vuoto"))))));
    }

    @ParameterizedTest
    @MethodSource("erroriTesto")
    @DisplayName("TC_RFGSI2_16: contenuti HTML del modulo sono mostrati con escape")
    void contenutiHtmlSonoEscapatiDopoUnErrore(
            final String campo,
            final String valore) throws Exception {
        when(service.emergenzeAttive(EMAIL_ADMIN))
                .thenReturn(List.of(new EmergenzaAttiva(7L, "Emergenza di prova")));
        final String titolo = "titolo".equals(campo) ? valore : TITOLO;
        final String testo = "testo".equals(campo) ? valore : TESTO;
        doThrow(new PubblicazioneAvvisoException(campo, M5))
                .when(service).pubblica(
                        EMAIL_ADMIN, new AvvisoPubblicazioneFormData("7", titolo, testo));

        final String html = mockMvc.perform(post(PATH)
                        .with(admin())
                        .with(csrf())
                        .param("idEmergenza", "7")
                        .param("titolo", titolo)
                        .param("testo", testo))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        assertTrue(html.contains("&lt;/textarea&gt;"));
        assertTrue(html.contains("&lt;script&gt;"));
        assertFalse(html.contains("<script>alert(1)</script>"));
    }

    @Test
    @DisplayName("TC_RFGSI2_17: AccessDeniedException nel GET restituisce 403")
    void accessoNegatoDalServizioNelGetRestituisce403() throws Exception {
        when(service.emergenzeAttive(EMAIL_ADMIN))
                .thenThrow(new AccessDeniedException("accesso negato"));

        mockMvc.perform(get(PATH).with(admin())).andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("TC_RFGSI2_17: AccessDeniedException nel POST restituisce 403")
    void accessoNegatoDalServizioNelPostRestituisce403() throws Exception {
        doThrow(new AccessDeniedException("accesso negato"))
                .when(service).pubblica(
                        EMAIL_ADMIN, new AvvisoPubblicazioneFormData("7", TITOLO, TESTO));

        mockMvc.perform(post(PATH)
                        .with(admin())
                        .with(csrf())
                        .param("idEmergenza", "7")
                        .param("titolo", TITOLO)
                        .param("testo", TESTO))
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("TC_RFGSI2_18: menu avvisi attivo sulla pagina di pubblicazione")
    void menuAvvisiHaVoceAttiva() throws Exception {
        when(service.emergenzeAttive(EMAIL_ADMIN))
                .thenReturn(List.of(new EmergenzaAttiva(7L, "Emergenza di prova")));

        mockMvc.perform(get(PATH).with(admin()))
                .andExpect(status().isOk())
                .andExpect(content().string(allOf(
                        containsString(
                                "href=\"" + PATH + "\" aria-current=\"page\""),
                        containsString("Nuovo avviso"))));
    }

    private static Stream<Arguments> erroriCaricamento() {
        return Stream.of(
                Arguments.of(new DataAccessResourceFailureException("database")),
                Arguments.of(new CannotCreateTransactionException("transazione")));
    }

    private static Stream<Arguments> erroriDiCampo() {
        return Stream.of(
                Arguments.of("idEmergenza", "Seleziona un'emergenza attiva."),
                Arguments.of("titolo", M4),
                Arguments.of("testo", M5));
    }

    private static Stream<Arguments> erroriTecnici() {
        return Stream.of(
                Arguments.of(new DataAccessResourceFailureException("database")),
                Arguments.of(new CannotCreateTransactionException("transazione")));
    }

    private static Stream<Arguments> erroriTesto() {
        return Stream.of(
                Arguments.of("titolo", "</textarea><script>alert(1)</script>"),
                Arguments.of("testo", "</textarea><script>alert(1)</script>"));
    }

    private static RequestPostProcessor admin() {
        return user(EMAIL_ADMIN).roles("PUBBLICO_AMMINISTRATORE");
    }

    private void whenPubblicazioneFallisce(final String campo, final String messaggio) {
        doThrow(new PubblicazioneAvvisoException(campo, messaggio))
                .when(service).pubblica(
                        EMAIL_ADMIN, new AvvisoPubblicazioneFormData("7", TITOLO, TESTO));
    }

    private int occurrences(final String text, final String value) {
        return (text.length() - text.replace(value, "").length()) / value.length();
    }

    private String main(final String html) {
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
                return main(html);
            }
        };
    }

    private String escapato(final String testo) {
        return testo.replace("'", "&#39;");
    }

    private String tagById(final String html, final String id) {
        final int idIndex = html.indexOf("id=\"" + id + "\"");
        final int tagStart = html.lastIndexOf("<", idIndex);
        final int tagEnd = html.indexOf(">", idIndex);
        return html.substring(tagStart, tagEnd + 1);
    }
}
