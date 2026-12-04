package it.unisa.c16.raduna.control;

import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import it.unisa.c16.raduna.config.SecurityConfiguration;
import it.unisa.c16.raduna.model.DettaglioNeed;
import it.unisa.c16.raduna.model.DettaglioPartecipazione;
import it.unisa.c16.raduna.service.CandidaturaNeedException;
import it.unisa.c16.raduna.service.LoginInputValidator;
import it.unisa.c16.raduna.service.VisualizzazioneNeedService;
import it.unisa.c16.raduna.service.VisualizzazionePartecipazioniService;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.CannotCreateTransactionException;

@WebMvcTest(controllers = {
    CandidaturaNeedControl.class,
    VisualizzazioneNeedControl.class,
    VisualizzazionePartecipazioniControl.class
})
@Import({
    SecurityConfiguration.class,
    LoginInputValidator.class
})
class CandidaturaNeedControlTest {

    private static final long NEED_ID = 193L;
    private static final long CANDIDATURA_ID = 77L;
    private static final String EMAIL_VOLONTARIO = "volontario@example.invalid";
    private static final String EMAIL_ALTERNATIVA = "altro@example.invalid";
    private static final String PATH_CANDIDATURA =
            "/volontario/needs/" + NEED_ID + "/candidatura";
    private static final String PATH_DETTAGLI = "/volontario/needs/" + NEED_ID;
    private static final String MESSAGGIO_CANDIDATURA =
            "Candidatura inviata. È in attesa di valutazione da parte del pubblico "
                    + "amministratore.";
    private static final String AVVISO_GIA_CANDIDATO =
            "Hai già inviato una candidatura per questo Need.";
    private static final String AVVISO_NON_CANDIDABILE =
            "Questo Need non accetta nuove candidature.";
    private static final String ERRORE_GET =
            "Non è stato possibile avviare la candidatura. Riprova più tardi.";
    private static final String ERRORE_POST =
            "La candidatura non è stata inviata. Riprova più tardi.";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DatiPartecipazioniControl datiPartecipazioniControl;

    @MockitoBean
    private VisualizzazioneNeedService visualizzazioneNeedService;

    @MockitoBean
    private VisualizzazionePartecipazioniService visualizzazionePartecipazioniService;

    @MockitoBean
    private UserDetailsService userDetailsService;

    @Test
    @DisplayName("TC_RFGPA1_01: GET anonimo reindirizzato al login senza chiamare il control")
    void getAnonimoVieneReindirizzatoAlLogin() throws Exception {
        mockMvc.perform(get(PATH_CANDIDATURA))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));

        verifyNoInteractions(datiPartecipazioniControl);
    }

    @Test
    @DisplayName("TC_RFGPA1_02: GET del pubblico amministratore negato")
    void getPubblicoAmministratoreVieneNegato() throws Exception {
        mockMvc.perform(get(PATH_CANDIDATURA)
                        .with(user("admin@example.invalid")
                                .roles("PUBBLICO_AMMINISTRATORE")))
                .andExpect(status().isForbidden());

        verifyNoInteractions(datiPartecipazioniControl);
    }

    @Test
    @DisplayName("TC_RFGPA1_03: POST anonimo reindirizzato al login senza chiamare il control")
    void postAnonimoVieneReindirizzatoAlLogin() throws Exception {
        mockMvc.perform(post(PATH_CANDIDATURA).with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));

        verifyNoInteractions(datiPartecipazioniControl);
    }

    @Test
    @DisplayName("TC_RFGPA1_04: POST del pubblico amministratore negato")
    void postPubblicoAmministratoreVieneNegato() throws Exception {
        mockMvc.perform(post(PATH_CANDIDATURA)
                        .with(user("admin@example.invalid")
                                .roles("PUBBLICO_AMMINISTRATORE"))
                        .with(csrf()))
                .andExpect(status().isForbidden());

        verifyNoInteractions(datiPartecipazioniControl);
    }

    @Test
    @DisplayName("TC_RFGPA1_05: POST senza CSRF negato senza chiamare il control")
    void postSenzaCsrfVieneNegato() throws Exception {
        mockMvc.perform(post(PATH_CANDIDATURA)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isForbidden());

        verifyNoInteractions(datiPartecipazioniControl);
    }

    @Test
    @DisplayName("TC_RFGPA1_06: GET mostra riepilogo e conferma senza registrare la candidatura")
    void getMostraPopupEUsaEmailAutenticata() throws Exception {
        final DettaglioNeed need = need("Punto di distribuzione", "aperto",
                List.of("Logistica"), List.of("Furgone"));
        doReturn(need).when(datiPartecipazioniControl)
                .verificaCandidatura(NEED_ID, EMAIL_VOLONTARIO);

        mockMvc.perform(get(PATH_CANDIDATURA)
                        .param("email", EMAIL_ALTERNATIVA)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("dettagli-need"))
                .andExpect(model().attribute("need", need))
                .andExpect(model().attribute("mostraConfermaCandidatura", true))
                .andExpect(content().string(allOf(
                        containsString("id=\"conferma-candidatura-dialog\""),
                        containsString("Punto di distribuzione"),
                        containsString("Terremoto Nocera"),
                        containsString("Via Garibaldi 13"),
                        containsString("Alta"),
                        containsString("Logistica"),
                        containsString("Furgone"),
                        containsString("name=\"_csrf\""),
                        containsString("Conferma candidatura"),
                        containsString("Annulla"),
                        containsString("id=\"annulla-conferma-candidatura\""),
                        containsString("method=\"post\""),
                        containsString("/volontario/needs/193"),
                        containsString("/js/candidatura-need.js"))));

        verify(datiPartecipazioniControl)
                .verificaCandidatura(NEED_ID, EMAIL_VOLONTARIO);
        verify(datiPartecipazioniControl, never())
                .registraCandidatura(NEED_ID, EMAIL_VOLONTARIO);
    }

    @Test
    @DisplayName("TC_RFGPA1_07: POST valida registra con l'email autenticata e mostra conferma")
    void postValidaRegistraEIgnoraParametroEmail() throws Exception {
        mockMvc.perform(post(PATH_CANDIDATURA)
                        .param("email", EMAIL_ALTERNATIVA)
                        .param("emailVolontario", EMAIL_ALTERNATIVA)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO"))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl(PATH_DETTAGLI))
                .andExpect(flash().attribute("messaggio", MESSAGGIO_CANDIDATURA));

        verify(datiPartecipazioniControl)
                .registraCandidatura(NEED_ID, EMAIL_VOLONTARIO);
        verify(datiPartecipazioniControl, never())
                .verificaCandidatura(NEED_ID, EMAIL_VOLONTARIO);
    }

    @Test
    @DisplayName("TC_RFGPA1_08: Need inesistente in GET restituisce 404")
    void getNeedInesistenteRestituisceNotFound() throws Exception {
        doThrow(new CandidaturaNeedException(
                CandidaturaNeedException.Motivo.NEED_INESISTENTE, "Need non trovato."))
                .when(datiPartecipazioniControl)
                .verificaCandidatura(NEED_ID, EMAIL_VOLONTARIO);

        mockMvc.perform(get(PATH_CANDIDATURA)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isNotFound());

        verify(datiPartecipazioniControl)
                .verificaCandidatura(NEED_ID, EMAIL_VOLONTARIO);
        verify(datiPartecipazioniControl, never())
                .registraCandidatura(NEED_ID, EMAIL_VOLONTARIO);
    }

    @Test
    @DisplayName("TC_RFGPA1_09: Need inesistente in POST restituisce 404")
    void postNeedInesistenteRestituisceNotFound() throws Exception {
        doThrow(new CandidaturaNeedException(
                CandidaturaNeedException.Motivo.NEED_INESISTENTE, "Need non trovato."))
                .when(datiPartecipazioniControl)
                .registraCandidatura(NEED_ID, EMAIL_VOLONTARIO);

        mockMvc.perform(richiestaPost())
                .andExpect(status().isNotFound());

        verify(datiPartecipazioniControl)
                .registraCandidatura(NEED_ID, EMAIL_VOLONTARIO);
    }

    @Test
    @DisplayName("TC_RFGPA1_10: GET per candidatura già presente mostra l'avviso")
    void getCandidatoMostraAvviso() throws Exception {
        verificaMotivoGet(
                CandidaturaNeedException.Motivo.GIA_CANDIDATO,
                AVVISO_GIA_CANDIDATO);
    }

    @Test
    @DisplayName("TC_RFGPA1_11: GET per Need non candidabile mostra l'avviso")
    void getNeedNonCandidabileMostraAvviso() throws Exception {
        verificaMotivoGet(
                CandidaturaNeedException.Motivo.NEED_NON_CANDIDABILE,
                AVVISO_NON_CANDIDABILE);
    }

    @Test
    @DisplayName("TC_RFGPA1_12: POST per candidatura già presente mostra l'avviso")
    void postCandidatoMostraAvviso() throws Exception {
        verificaMotivoPost(
                CandidaturaNeedException.Motivo.GIA_CANDIDATO,
                AVVISO_GIA_CANDIDATO);
    }

    @Test
    @DisplayName("TC_RFGPA1_13: POST per Need non candidabile mostra l'avviso")
    void postNeedNonCandidabileMostraAvviso() throws Exception {
        verificaMotivoPost(
                CandidaturaNeedException.Motivo.NEED_NON_CANDIDABILE,
                AVVISO_NON_CANDIDABILE);
    }

    @Test
    @DisplayName("TC_RFGPA1_14: DataAccessException in GET mostra l'errore previsto")
    void getErroreAccessoDatiMostraErrorePrevisto() throws Exception {
        verificaErroreTecnicoGet(
                new DataAccessResourceFailureException("errore dati riservato"),
                ERRORE_GET);
    }

    @Test
    @DisplayName("TC_RFGPA1_15: TransactionException in GET mostra l'errore previsto")
    void getErroreTransazioneMostraErrorePrevisto() throws Exception {
        verificaErroreTecnicoGet(
                new CannotCreateTransactionException("errore transazione riservato"),
                ERRORE_GET);
    }

    @Test
    @DisplayName("TC_RFGPA1_16: DataAccessException in POST mostra l'errore previsto")
    void postErroreAccessoDatiMostraErrorePrevisto() throws Exception {
        verificaErroreTecnicoPost(
                new DataAccessResourceFailureException("errore dati riservato"),
                ERRORE_POST);
    }

    @Test
    @DisplayName("TC_RFGPA1_17: TransactionException in POST mostra l'errore previsto")
    void postErroreTransazioneMostraErrorePrevisto() throws Exception {
        verificaErroreTecnicoPost(
                new CannotCreateTransactionException("errore transazione riservato"),
                ERRORE_POST);
    }

    @Test
    @DisplayName("TC_RFGPA1_18: pagina dettagli aperta offre i collegamenti previsti")
    void dettagliNeedApertoMostraLinkCandidatura() throws Exception {
        doReturn(Optional.of(need("Need aperto", "aperto", List.of(), List.of())))
                .when(visualizzazioneNeedService).visualizzaDettagliNeed(NEED_ID);

        mockMvc.perform(get(PATH_DETTAGLI)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("dettagli-need"))
                .andExpect(model().attributeDoesNotExist(
                        "partecipazione", "mostraConfermaCandidatura"))
                .andExpect(content().string(allOf(
                        containsString("Torna alla lista"),
                        containsString("href=\"/volontario/needs\""),
                        containsString("Candidati"),
                        containsString("/volontario/needs/193/candidatura"),
                        not(containsString("conferma-candidatura-dialog")),
                        not(containsString("/js/candidatura-need.js")))));
    }

    @Test
    @DisplayName("TC_RFGPA1_19: avviso per Need chiuso compare una sola volta")
    void dettagliNeedChiusoNonDuplicaAvvisoCandidatura() throws Exception {
        doReturn(Optional.of(need("Need chiuso", "chiuso", List.of(), List.of())))
                .doReturn(Optional.of(need("Need coperto", "coperto", List.of(), List.of())))
                .doReturn(Optional.of(need("Need chiuso", "chiuso", List.of(), List.of())))
                .when(visualizzazioneNeedService).visualizzaDettagliNeed(NEED_ID);

        final MvcResult risultatoChiuso = mockMvc.perform(get(PATH_DETTAGLI)
                        .flashAttr("messaggio", "Messaggio di conferma")
                        .flashAttr("avviso", AVVISO_NON_CANDIDABILE)
                        .flashAttr("errore", "Errore temporaneo")
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andReturn();

        final String htmlChiuso = risultatoChiuso.getResponse().getContentAsString();
        assertEquals(1, conta(htmlChiuso, AVVISO_NON_CANDIDABILE));
        assertEquals(1, conta(htmlChiuso, "Messaggio di conferma"));
        assertEquals(1, conta(htmlChiuso, "Errore temporaneo"));
        assertFalse(htmlChiuso.contains("Candidati"));

        final MvcResult risultatoCoperto = mockMvc.perform(get(PATH_DETTAGLI)
                        .flashAttr("avviso", AVVISO_NON_CANDIDABILE)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andReturn();
        final String htmlCoperto = risultatoCoperto.getResponse().getContentAsString();
        assertEquals(1, conta(htmlCoperto, AVVISO_NON_CANDIDABILE));
        assertFalse(htmlCoperto.contains("Candidati"));

        final MvcResult risultatoSenzaAvviso = mockMvc.perform(get(PATH_DETTAGLI)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andReturn();
        final String htmlSenzaAvviso =
                risultatoSenzaAvviso.getResponse().getContentAsString();
        assertEquals(1, conta(htmlSenzaAvviso, AVVISO_NON_CANDIDABILE));
        assertFalse(htmlSenzaAvviso.contains("Candidati"));
    }

    @Test
    @DisplayName("TC_RFGPA1_20: popup gestisce liste vuote e codifica il nome HTML")
    void popupListeVuoteENomeHtmlSonoGestiti() throws Exception {
        final String nomeHtml = "<script>alert('x')</script>";
        final DettaglioNeed need = need(nomeHtml, "APERTO", List.of(), List.of());
        doReturn(need).when(datiPartecipazioniControl)
                .verificaCandidatura(NEED_ID, EMAIL_VOLONTARIO);

        final MvcResult risultato = mockMvc.perform(get(PATH_CANDIDATURA)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andReturn();

        final String html = risultato.getResponse().getContentAsString();
        assertTrue(html.contains("Nessuna competenza specificata."));
        assertTrue(html.contains("Nessun mezzo o attrezzatura specificato."));
        assertTrue(html.contains("&lt;script&gt;"));
        assertFalse(html.contains(nomeHtml));
    }

    @Test
    @DisplayName("TC_RFGPA1_21: pagina partecipazione esclude gli elementi di candidatura")
    void paginaPartecipazioneNonMostraElementiCandidatura() throws Exception {
        final DettaglioNeed need = need("Need partecipazione", "chiuso", List.of(), List.of());
        final DettaglioPartecipazione partecipazione = new DettaglioPartecipazione(
                CANDIDATURA_ID, need, "RIFIUTATA", null, null, 0, false);
        doReturn(Optional.of(partecipazione)).when(visualizzazionePartecipazioniService)
                .visualizzaDettaglioPartecipazione(CANDIDATURA_ID, EMAIL_VOLONTARIO);

        final MvcResult risultato = mockMvc.perform(get(
                        "/volontario/partecipazioni/" + CANDIDATURA_ID + "/dettaglio")
                        .flashAttr("messaggio", "Messaggio partecipazione")
                        .flashAttr("errore", "Errore partecipazione")
                        .flashAttr("avviso", "Avviso partecipazione")
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("dettagli-need"))
                .andExpect(model().attribute("partecipazione", partecipazione))
                .andExpect(content().string(allOf(
                        containsString("Torna alle partecipazioni"),
                        containsString("/volontario/partecipazioni"),
                        not(containsString("Candidati")),
                        not(containsString("conferma-candidatura-dialog")),
                        not(containsString("non accetta nuove candidature")),
                        not(containsString("/js/candidatura-need.js")))))
                .andReturn();

        final String html = risultato.getResponse().getContentAsString();
        assertEquals(1, conta(html, "Messaggio partecipazione"));
        assertEquals(1, conta(html, "Errore partecipazione"));
        verify(visualizzazionePartecipazioniService)
                .visualizzaDettaglioPartecipazione(CANDIDATURA_ID, EMAIL_VOLONTARIO);
    }

    @Test
    @DisplayName("TC_RFGPA1_38: partecipazione a un Need aperto non offre la candidatura")
    void paginaPartecipazioneNeedApertoNonMostraCandidati() throws Exception {
        final DettaglioNeed need = need("Need partecipazione", "aperto", List.of(), List.of());
        final DettaglioPartecipazione partecipazione = new DettaglioPartecipazione(
                CANDIDATURA_ID, need, "In attesa di valutazione", null, null, 0, true);
        doReturn(Optional.of(partecipazione)).when(visualizzazionePartecipazioniService)
                .visualizzaDettaglioPartecipazione(CANDIDATURA_ID, EMAIL_VOLONTARIO);

        mockMvc.perform(get("/volontario/partecipazioni/" + CANDIDATURA_ID + "/dettaglio")
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(content().string(allOf(
                        containsString("Torna alle partecipazioni"),
                        containsString("Annulla partecipazione"),
                        not(containsString("Candidati")),
                        not(containsString("/volontario/needs/193/candidatura")),
                        not(containsString("conferma-candidatura-dialog")))));
    }

    private MockHttpServletRequestBuilder richiestaPost() {
        return post(PATH_CANDIDATURA)
                .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO"))
                .with(csrf());
    }

    private void verificaMotivoGet(
            final CandidaturaNeedException.Motivo motivo,
            final String messaggio) throws Exception {
        doThrow(new CandidaturaNeedException(motivo, messaggio))
                .when(datiPartecipazioniControl)
                .verificaCandidatura(NEED_ID, EMAIL_VOLONTARIO);

        mockMvc.perform(get(PATH_CANDIDATURA)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl(PATH_DETTAGLI))
                .andExpect(flash().attribute("avviso", messaggio));
    }

    private void verificaMotivoPost(
            final CandidaturaNeedException.Motivo motivo,
            final String messaggio) throws Exception {
        doThrow(new CandidaturaNeedException(motivo, messaggio))
                .when(datiPartecipazioniControl)
                .registraCandidatura(NEED_ID, EMAIL_VOLONTARIO);

        mockMvc.perform(richiestaPost())
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl(PATH_DETTAGLI))
                .andExpect(flash().attribute("avviso", messaggio));
    }

    private void verificaErroreTecnicoGet(
            final RuntimeException eccezione,
            final String messaggio) throws Exception {
        doThrow(eccezione).when(datiPartecipazioniControl)
                .verificaCandidatura(NEED_ID, EMAIL_VOLONTARIO);

        mockMvc.perform(get(PATH_CANDIDATURA)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl(PATH_DETTAGLI))
                .andExpect(flash().attribute("errore", messaggio));
    }

    private void verificaErroreTecnicoPost(
            final RuntimeException eccezione,
            final String messaggio) throws Exception {
        doThrow(eccezione).when(datiPartecipazioniControl)
                .registraCandidatura(NEED_ID, EMAIL_VOLONTARIO);

        mockMvc.perform(richiestaPost())
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl(PATH_DETTAGLI))
                .andExpect(flash().attribute("errore", messaggio));
    }

    private DettaglioNeed need(
            final String nome,
            final String stato,
            final List<String> competenze,
            final List<String> mezzi) {
        return new DettaglioNeed(
                NEED_ID,
                nome,
                "Terremoto Nocera",
                "Logistica",
                "Via Garibaldi 13, Nocera Inferiore",
                "Distribuzione beni",
                "Alta",
                competenze,
                mezzi,
                15,
                6,
                stato);
    }

    private int conta(final String testo, final String occorrenza) {
        int conteggio = 0;
        int posizione = testo.indexOf(occorrenza);
        while (posizione >= 0) {
            conteggio++;
            posizione = testo.indexOf(occorrenza, posizione + occorrenza.length());
        }
        return conteggio;
    }
}
