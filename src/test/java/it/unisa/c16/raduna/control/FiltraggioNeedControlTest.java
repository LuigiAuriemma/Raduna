package it.unisa.c16.raduna.control;

import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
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
import it.unisa.c16.raduna.model.Coordinate;
import it.unisa.c16.raduna.model.NeedConCoordinate;
import it.unisa.c16.raduna.service.DistanzaService;
import it.unisa.c16.raduna.service.LoginInputValidator;
import it.unisa.c16.raduna.service.VisualizzazioneNeedService;
import it.unisa.c16.raduna.storage.CategoriaDao;
import it.unisa.c16.raduna.storage.NeedDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import it.unisa.c16.raduna.storage.ZonaCapDao;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.CannotCreateTransactionException;

@WebMvcTest(controllers = VisualizzazioneNeedControl.class)
@Import({
    SecurityConfiguration.class,
    LoginInputValidator.class,
    VisualizzazioneNeedService.class,
    DistanzaService.class
})
class FiltraggioNeedControlTest {

    private static final String NEEDS_PATH = "/volontario/needs";
    private static final String FILTRO_PATH = NEEDS_PATH + "/filtro";
    private static final String EMAIL_VOLONTARIO = "volontario@example.invalid";
    private static final String EMAIL_ALTERNATIVA = "altro@example.invalid";
    private static final String POSIZIONE_VOLONTARIO =
            "Via Roma 10, 47035 Gambettola";
    private static final Coordinate COORDINATE_VOLONTARIO =
            new Coordinate(44.117500, 12.337000);
    private static final List<String> CATEGORIE =
            List.of("Alluvioni", "Incendi", "Terremoti");
    private static final String ERRORE_FILTRO =
            "Non è stato possibile applicare il filtro. Riprova più tardi.";
    private static final String ERRORE_APERTURA =
            "Non è stato possibile aprire il filtro. Riprova più tardi.";
    private static final String ERRORE_RECUPERO =
            "Non è stato possibile recuperare i Need. Riprova più tardi.";
    private static final String ERRORE_NESSUN_RISULTATO =
            "Nessun Need corrisponde ai criteri inseriti. Modifica i filtri e riprova.";
    private static final List<NeedConCoordinate> NEEDS = List.of(
            creaNeed(1L, "Svuotamento cantine via Emilia", "Alluvioni",
                    new Coordinate(44.105750, 12.399950)),
            creaNeed(2L, "Soccorso esondazione fiume Savio", "Alluvioni",
                    new Coordinate(44.124770, 12.236322)),
            creaNeed(3L, "Rimozione detriti Forlimpopoli", "Alluvioni",
                    new Coordinate(44.182600, 12.118900)),
            creaNeed(4L, "Presidio antincendio Mercato Saraceno", "Incendi",
                    new Coordinate(43.991400, 12.176089)));

    @Autowired
    private MockMvc mockMvc;

    @MockitoSpyBean
    private VisualizzazioneNeedService service;

    @MockitoBean
    private CategoriaDao categoriaDao;

    @MockitoBean
    private NeedDao needDao;

    @MockitoBean
    private UtenteDao utenteDao;

    @MockitoBean
    private ZonaCapDao zonaCapDao;

    @MockitoBean
    private UserDetailsService userDetailsService;

    @Test
    @DisplayName("TC_GN1_1: Annulla chiude il modulo senza applicare filtri")
    void annullaMantieneListaCompletaSenzaLeggereCategorie() throws Exception {
        configuraListaCompleta();

        mockMvc.perform(richiestaFiltro("Annulla", "Alluvioni", "15"))
                .andExpect(status().isOk())
                .andExpect(view().name("lista-need"))
                .andExpect(model().attribute("mostraFiltro", false))
                .andExpect(model().attribute("needsDisponibili", true))
                .andExpect(model().attribute("filtroAttivo", false))
                .andExpect(content().string(allOf(
                        containsString("Svuotamento cantine via Emilia"),
                        containsString("Soccorso esondazione fiume Savio"),
                        containsString("Rimozione detriti Forlimpopoli"),
                        containsString("Presidio antincendio Mercato Saraceno"),
                        not(containsString("Rimuovi filtri")))));

        verify(service).visualizzaNeedAperti(EMAIL_VOLONTARIO);
        verify(service, never()).filtraNeedAperti(
                anyString(), anyString(), anyString());
        verifyNoInteractions(categoriaDao);
    }

    @Test
    @DisplayName("TC_GN1_2: senza criteri evidenzia entrambi i campi")
    void senzaCriteriEvidenziaEntrambiICampi() throws Exception {
        configuraFiltroConLista();

        final String html = mockMvc.perform(richiestaFiltro(
                        "Applica filtri", "", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("lista-need"))
                .andExpect(model().attribute("needs", hasSize(4)))
                .andExpect(model().attribute("mostraFiltro", true))
                .andExpect(model().attribute("campiErrore",
                        containsInAnyOrder("categoria", "distanzaMassima")))
                .andExpect(content().string(allOf(
                        containsString(
                                "Inserisci almeno un criterio: categoria o distanza massima."),
                        containsString("aria-invalid=\"true\""),
                        containsString("class=\"campo is-invalid\""),
                        containsString("Svuotamento cantine via Emilia"),
                        containsString("Presidio antincendio Mercato Saraceno"))))
                .andReturn()
                .getResponse()
                .getContentAsString();

        assertEquals(2, contaOccorrenze(html, "class=\"campo is-invalid\""));
        assertEquals(2, contaOccorrenze(html, "aria-invalid=\"true\""));
    }

    @Test
    @DisplayName("TC_GN1_3: una distanza non numerica evidenzia solo la distanza")
    void distanzaNonNumericaEvidenziaSoloLaDistanza() throws Exception {
        configuraFiltroConLista();

        final String html = mockMvc.perform(
                        richiestaFiltro("Applica filtri", "Alluvioni", "quindici"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("campiErrore",
                        Set.of("distanzaMassima")))
                .andExpect(model().attribute("distanzaMassima", "quindici"))
                .andExpect(content().string(allOf(
                        containsString(
                                "La distanza massima deve essere un numero, ad esempio 15 o 7,5."),
                        containsString("Svuotamento cantine via Emilia"),
                        containsString("Presidio antincendio Mercato Saraceno"))))
                .andReturn()
                .getResponse()
                .getContentAsString();

        assertEquals(1, contaOccorrenze(html, "class=\"campo is-invalid\""));
        assertEquals(1, contaOccorrenze(html, "aria-invalid=\"true\""));
        assertTrue(html.contains("value=\"quindici\""));
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-5"})
    @DisplayName("TC_GN1_4: distanza non positiva evidenzia solo la distanza")
    void distanzaNonPositivaEvidenziaSoloLaDistanza(
            final String distanza) throws Exception {
        configuraFiltroConLista();

        final String html = mockMvc.perform(
                        richiestaFiltro("Applica filtri", "Alluvioni", distanza))
                .andExpect(status().isOk())
                .andExpect(model().attribute("campiErrore",
                        Set.of("distanzaMassima")))
                .andExpect(model().attribute("distanzaMassima", distanza))
                .andExpect(content().string(allOf(
                        containsString("La distanza massima deve essere maggiore di 0."),
                        containsString("Svuotamento cantine via Emilia"),
                        containsString("Presidio antincendio Mercato Saraceno"))))
                .andReturn()
                .getResponse()
                .getContentAsString();

        assertEquals(1, contaOccorrenze(html, "class=\"campo is-invalid\""));
        assertEquals(1, contaOccorrenze(html, "aria-invalid=\"true\""));
    }

    @Test
    @DisplayName("TC_GN1_5: un errore temporaneo del filtro mostra la lista completa")
    void erroreTemporaneoFiltroMostraListaCompleta() throws Exception {
        configuraPosizioneVolontario();
        when(categoriaDao.findAll()).thenReturn(CATEGORIE);
        when(needDao.findOpenNeedsWithCoordinates())
                .thenThrow(new DataAccessResourceFailureException(
                        "dettaglio tecnico riservato"))
                .thenReturn(NEEDS);

        mockMvc.perform(richiestaFiltro("Applica filtri", "Alluvioni", "15"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("needs", hasSize(4)))
                .andExpect(model().attribute("mostraFiltro", false))
                .andExpect(model().attribute("erroreTecnico", true))
                .andExpect(model().attribute("errore", ERRORE_FILTRO))
                .andExpect(content().string(allOf(
                        containsString(ERRORE_FILTRO),
                        containsString("Svuotamento cantine via Emilia"),
                        containsString("Presidio antincendio Mercato Saraceno"),
                        not(containsString("dettaglio tecnico riservato")))));
    }

    @Test
    @DisplayName("TC_GN1_6: nessun risultato mantiene aperto il filtro")
    void nessunRisultatoMantieneApertoIlFiltro() throws Exception {
        configuraFiltroConLista();

        mockMvc.perform(richiestaFiltro("Applica filtri", "Incendi", "15"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("needs", List.of()))
                .andExpect(model().attribute("mostraFiltro", true))
                .andExpect(model().attribute("filtroSenzaRisultati", true))
                .andExpect(model().attribute("categoriaSelezionata", "Incendi"))
                .andExpect(model().attribute("distanzaMassima", "15"))
                .andExpect(model().attribute("campiErrore", Set.of()))
                .andExpect(model().attributeDoesNotExist("errore"))
                .andExpect(content().string(allOf(
                        containsString(ERRORE_NESSUN_RISULTATO),
                        not(containsString("Nessun Need aperto al momento.")),
                        not(containsString("Presidio antincendio Mercato Saraceno")))));
    }

    @Test
    @DisplayName("TC_GN1_7: filtra esclusivamente per categoria")
    void filtraPerCategoria() throws Exception {
        configuraFiltroConLista();

        mockMvc.perform(richiestaFiltro("Applica filtri", "Alluvioni", ""))
                .andExpect(status().isOk())
                .andExpect(model().attribute("needs", hasSize(3)))
                .andExpect(model().attribute("filtroAttivo", true))
                .andExpect(model().attributeDoesNotExist("errore"))
                .andExpect(content().string(allOf(
                        containsString("Svuotamento cantine via Emilia"),
                        containsString("Soccorso esondazione fiume Savio"),
                        containsString("Rimozione detriti Forlimpopoli"),
                        not(containsString("Presidio antincendio Mercato Saraceno")))));
    }

    @Test
    @DisplayName("TC_GN1_8: filtra esclusivamente per distanza")
    void filtraPerDistanza() throws Exception {
        configuraFiltroConLista();

        mockMvc.perform(richiestaFiltro("Applica filtri", "", "15"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("needs", hasSize(2)))
                .andExpect(content().string(allOf(
                        containsString("Svuotamento cantine via Emilia"),
                        containsString("Soccorso esondazione fiume Savio"),
                        not(containsString("Rimozione detriti Forlimpopoli")),
                        not(containsString("Presidio antincendio Mercato Saraceno")))));
    }

    @Test
    @DisplayName("TC_GN1_9: categoria e distanza mostrano il filtro attivo")
    void filtraPerCategoriaEDistanza() throws Exception {
        configuraFiltroConLista();

        mockMvc.perform(richiestaFiltro("Applica filtri", "Alluvioni", "15"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("needs", hasSize(2)))
                .andExpect(model().attribute("filtroAttivo", true))
                .andExpect(content().string(allOf(
                        containsString("Svuotamento cantine via Emilia"),
                        containsString("Soccorso esondazione fiume Savio"),
                        not(containsString("Rimozione detriti Forlimpopoli")),
                        not(containsString("Presidio antincendio Mercato Saraceno")),
                        containsString("2 Need trovati"),
                        containsString("Categoria: Alluvioni"),
                        containsString("Entro 15 km"),
                        containsString("Rimuovi filtri"))));
    }

    @Test
    @DisplayName("TC_RFGN7_01: mostraFiltro apre il modulo con categorie e campi")
    void mostraFiltroApreIlModuloCompleto() throws Exception {
        configuraFiltroConLista();

        mockMvc.perform(get(NEEDS_PATH)
                        .param("mostraFiltro", "true")
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("lista-need"))
                .andExpect(model().attribute("mostraFiltro", true))
                .andExpect(model().attribute("categorie", CATEGORIE))
                .andExpect(content().string(allOf(
                        containsString("<label for=\"categoria\""),
                        containsString("<label for=\"distanzaMassima\""),
                        containsString("Alluvioni"),
                        containsString("Incendi"),
                        containsString("Terremoti"),
                        containsString("Applica filtri"),
                        containsString("Annulla"))));
    }

    @Test
    @DisplayName("TC_RFGN7_02: l'anonimo viene reindirizzato al login")
    void accessoAnonimoVieneReindirizzatoAlLogin() throws Exception {
        mockMvc.perform(get(FILTRO_PATH))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));

        verifyNoInteractions(service);
    }

    @Test
    @DisplayName("TC_RFGN7_03: il pubblico amministratore riceve 403")
    void accessoPubblicoAmministratoreVieneNegato() throws Exception {
        mockMvc.perform(get(FILTRO_PATH)
                        .with(user("admin@example.invalid")
                                .roles("PUBBLICO_AMMINISTRATORE")))
                .andExpect(status().isForbidden());

        verifyNoInteractions(service);
    }

    @Test
    @DisplayName("TC_RFGN7_04: il filtro usa l'email autenticata")
    void filtroIgnoraEmailDiversaDaQuellaAutenticata() throws Exception {
        configuraFiltroConLista();

        mockMvc.perform(get(FILTRO_PATH)
                        .param("email", EMAIL_ALTERNATIVA)
                        .param("azione", "Applica filtri")
                        .param("categoria", "Alluvioni")
                        .param("distanzaMassima", "")
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("lista-need"));

        verify(service).filtraNeedAperti(EMAIL_VOLONTARIO, "Alluvioni", "");
        verify(utenteDao).findReferencePositionByVolunteerEmail(EMAIL_VOLONTARIO);
    }

    @Test
    @DisplayName("TC_RFGN7_05: senza posizione non applica il filtro per distanza")
    void posizioneAssenteMostraErroreESegueListaCompleta()
            throws Exception {
        when(utenteDao.findReferencePositionByVolunteerEmail(EMAIL_VOLONTARIO))
                .thenReturn(Optional.empty());
        when(categoriaDao.findAll()).thenReturn(CATEGORIE);
        when(needDao.findOpenNeedsWithCoordinates()).thenReturn(NEEDS);

        final String html = mockMvc.perform(
                        richiestaFiltro("Applica filtri", "", "15"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("needs", hasSize(4)))
                .andExpect(model().attribute("distanzaMassima", "15"))
                .andExpect(model().attribute("campiErrore",
                        Set.of("distanzaMassima")))
                .andExpect(content().string(allOf(
                        containsString(
                                "La tua posizione di riferimento non è disponibile: "
                                        + "non è possibile filtrare per distanza."),
                        containsString("Svuotamento cantine via Emilia"),
                        containsString("Presidio antincendio Mercato Saraceno"),
                        not(containsString(ERRORE_NESSUN_RISULTATO)))))
                .andReturn()
                .getResponse()
                .getContentAsString();

        assertEquals(1, contaOccorrenze(html, "class=\"campo is-invalid\""));
        assertEquals(1, contaOccorrenze(html, "aria-invalid=\"true\""));
    }

    @Test
    @DisplayName("TC_RFGN7_06: un errore categorie chiude il modulo")
    void erroreCategorieChiudeModuloEMantieneLista() throws Exception {
        configuraListaCompleta();
        when(categoriaDao.findAll()).thenThrow(
                new DataAccessResourceFailureException("dettaglio categorie"));

        mockMvc.perform(get(NEEDS_PATH)
                        .param("mostraFiltro", "true")
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(model().attribute("needs", hasSize(4)))
                .andExpect(model().attribute("mostraFiltro", false))
                .andExpect(model().attribute("erroreTecnico", true))
                .andExpect(model().attribute("errore", ERRORE_APERTURA))
                .andExpect(content().string(allOf(
                        containsString(ERRORE_APERTURA),
                        containsString("Svuotamento cantine via Emilia"),
                        containsString("Presidio antincendio Mercato Saraceno"),
                        not(containsString("dettaglio categorie")))));
    }

    @ParameterizedTest
    @MethodSource("erroriRecuperoLista")
    @DisplayName("TC_RFGN7_07: una lista irrecuperabile non mostra stato vuoto")
    void erroreRecuperoListaMostraMessaggioTecnico(
            final RuntimeException eccezione) throws Exception {
        configuraPosizioneVolontario();
        when(categoriaDao.findAll()).thenReturn(CATEGORIE);
        when(needDao.findOpenNeedsWithCoordinates()).thenThrow(eccezione);

        mockMvc.perform(richiestaFiltro("Applica filtri", "Alluvioni", "15"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("needsDisponibili", false))
                .andExpect(model().attribute("mostraFiltro", false))
                .andExpect(model().attribute("erroreTecnico", true))
                .andExpect(model().attribute("errore", ERRORE_RECUPERO))
                .andExpect(content().string(allOf(
                        containsString(ERRORE_RECUPERO),
                        not(containsString("Nessun Need aperto al momento.")),
                        not(containsString("Svuotamento cantine via Emilia")))));
    }

    @Test
    @DisplayName("TC_RFGN7_08: un errore caricando le categorie chiude il filtro")
    void erroreCategorieDuranteValidazioneChiudeModulo()
            throws Exception {
        configuraListaCompleta();
        when(categoriaDao.findAll()).thenThrow(
                new DataAccessResourceFailureException("dettaglio categorie"));

        mockMvc.perform(richiestaFiltro("Applica filtri", "", ""))
                .andExpect(status().isOk())
                .andExpect(model().attribute("needs", hasSize(4)))
                .andExpect(model().attribute("mostraFiltro", false))
                .andExpect(model().attribute("erroreTecnico", true))
                .andExpect(model().attribute("errore", ERRORE_FILTRO))
                .andExpect(content().string(allOf(
                        containsString(ERRORE_FILTRO),
                        containsString("Svuotamento cantine via Emilia"),
                        containsString("Presidio antincendio Mercato Saraceno"))));
    }

    @Test
    @DisplayName("TC_RFGN7_09: il valore categoria pericoloso viene codificato")
    void categoriaHtmlVieneCodificataNelRisultato() throws Exception {
        configuraFiltroConLista();
        final String categoria = "<script>alert(1)</script>";

        final String html = mockMvc.perform(
                        richiestaFiltro("Applica filtri", categoria, ""))
                .andExpect(status().isOk())
                .andExpect(model().attribute("campiErrore",
                        Set.of("categoria")))
                .andExpect(content().string(allOf(
                        containsString("Seleziona una categoria valida."),
                        not(containsString(categoria)),
                        containsString("&lt;script&gt;alert(1)&lt;/script&gt;"))))
                .andReturn()
                .getResponse()
                .getContentAsString();

        assertFalse(html.contains(categoria));
    }

    private static Stream<Arguments> erroriRecuperoLista() {
        return Stream.of(
                Arguments.of(new DataAccessResourceFailureException(
                        "database non disponibile")),
                Arguments.of(new CannotCreateTransactionException(
                        "transazione non disponibile")));
    }

    private static NeedConCoordinate creaNeed(
            final long id,
            final String nome,
            final String categoria,
            final Coordinate coordinate) {
        return new NeedConCoordinate(id, nome, categoria, 1, 5, coordinate);
    }

    private MockHttpServletRequestBuilder richiestaFiltro(
            final String azione,
            final String categoria,
            final String distanzaMassima) {
        return get(FILTRO_PATH)
                .param("azione", azione)
                .param("categoria", categoria)
                .param("distanzaMassima", distanzaMassima)
                .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO"));
    }

    private void configuraListaCompleta() {
        configuraPosizioneELista();
    }

    private void configuraFiltroConLista() {
        configuraListaCompleta();
        when(categoriaDao.findAll()).thenReturn(CATEGORIE);
    }

    private void configuraPosizioneELista() {
        configuraPosizioneVolontario();
        when(needDao.findOpenNeedsWithCoordinates()).thenReturn(NEEDS);
    }

    private void configuraPosizioneVolontario() {
        when(utenteDao.findReferencePositionByVolunteerEmail(EMAIL_VOLONTARIO))
                .thenReturn(Optional.of(POSIZIONE_VOLONTARIO));
        when(zonaCapDao.findCoordinatesByCap("47035"))
                .thenReturn(Optional.of(COORDINATE_VOLONTARIO));
    }

    private int contaOccorrenze(final String text, final String token) {
        return (text.length() - text.replace(token, "").length()) / token.length();
    }
}
