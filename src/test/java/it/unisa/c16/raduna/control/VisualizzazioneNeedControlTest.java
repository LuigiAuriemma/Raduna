package it.unisa.c16.raduna.control;

import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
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
import it.unisa.c16.raduna.model.NeedInLista;
import it.unisa.c16.raduna.service.DistanzaService;
import it.unisa.c16.raduna.service.LoginInputValidator;
import it.unisa.c16.raduna.service.VisualizzazioneNeedService;
import it.unisa.c16.raduna.storage.CategoriaDao;
import it.unisa.c16.raduna.storage.NeedDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import it.unisa.c16.raduna.storage.ZonaCapDao;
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
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.CannotCreateTransactionException;

@WebMvcTest(controllers = VisualizzazioneNeedControl.class)
@Import({
    SecurityConfiguration.class,
    LoginInputValidator.class,
    VisualizzazioneNeedService.class,
    DistanzaService.class
})
class VisualizzazioneNeedControlTest {

    private static final String PATH = "/volontario/needs";
    private static final String EMAIL_VOLONTARIO = "volontario@example.invalid";
    private static final String ERRORE_RECUPERO =
            "Non è stato possibile recuperare i Need. Riprova più tardi.";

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
    @DisplayName("TC_RFGN1_01: l'anonimo viene reindirizzato al login")
    void accessoAnonimoVieneReindirizzatoAlLogin() throws Exception {
        mockMvc.perform(get(PATH))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));

        verifyNoInteractions(service, needDao, utenteDao, zonaCapDao);
    }

    @Test
    @DisplayName("TC_RFGN1_02: il pubblico amministratore riceve 403")
    void accessoPubblicoAmministratoreVieneNegato() throws Exception {
        mockMvc.perform(get(PATH)
                        .with(user("admin@example.invalid")
                                .roles("PUBBLICO_AMMINISTRATORE")))
                .andExpect(status().isForbidden());

        verifyNoInteractions(service, needDao, utenteDao, zonaCapDao);
    }

    @Test
    @DisplayName("TC_RFGN1_03: il servizio riceve l'email autenticata")
    void volontarioUsaEmailAutenticataIgnorandoParametroEmail() throws Exception {
        doReturn(List.of()).when(service).visualizzaNeedAperti(EMAIL_VOLONTARIO);

        mockMvc.perform(get(PATH)
                        .param("email", "altro@example.invalid")
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("lista-need"));

        verify(service).visualizzaNeedAperti(EMAIL_VOLONTARIO);
    }

    @Test
    @DisplayName("TC_RFGN1_04: la lista mostra Need, categoria, distanza e copertura")
    void listaPopolataMostraInformazioniDelNeed() throws Exception {
        final NeedInLista need =
                new NeedInLista(101L, "Rimozione detriti", "Logistica", 6, 15, 8.006);
        doReturn(List.of(need)).when(service).visualizzaNeedAperti(EMAIL_VOLONTARIO);

        mockMvc.perform(get(PATH)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("lista-need"))
                .andExpect(model().attribute("needs", List.of(need)))
                .andExpect(model().attribute("needsDisponibili", true))
                .andExpect(content().string(allOf(
                        containsString("Rimozione detriti"),
                        containsString("Logistica"),
                        containsString("circa 8 km"),
                        containsString("6/15 volontari"))));

        verify(service).visualizzaNeedAperti(EMAIL_VOLONTARIO);
    }

    @Test
    @DisplayName("TC_RFGN1_05: la lista vuota mostra il messaggio previsto")
    void listaVuotaMostraMessaggioInformativoSenzaErrore() throws Exception {
        doReturn(List.of()).when(service).visualizzaNeedAperti(EMAIL_VOLONTARIO);

        mockMvc.perform(get(PATH)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("lista-need"))
                .andExpect(model().attribute("needs", List.of()))
                .andExpect(model().attribute("needsDisponibili", true))
                .andExpect(model().attributeDoesNotExist("errore"))
                .andExpect(content().string(containsString(
                        "Nessun Need aperto al momento.")));
    }

    @Test
    @DisplayName("TC_RFGN1_06: un errore dati non viene mostrato come lista vuota")
    void erroreAccessoDatiMostraMessaggioGenerico() throws Exception {
        verificaErroreDati(
                new DataAccessResourceFailureException("dettaglio tecnico riservato"));
    }

    @Test
    @DisplayName("TC_RFGN1_06: un errore di transazione non espone dettagli")
    void erroreCreazioneTransazioneMostraMessaggioGenerico() throws Exception {
        verificaErroreDati(
                new CannotCreateTransactionException("dettaglio transazione riservato"));
    }

    @Test
    @DisplayName("TC_RFGN1_09: la distanza zero è mostrata come circa zero km")
    void distanzaZeroVieneMostrata() throws Exception {
        final NeedInLista need =
                new NeedInLista(102L, "Supporto logistico", "Logistica", 0, 3, 0.0);
        doReturn(List.of(need)).when(service).visualizzaNeedAperti(EMAIL_VOLONTARIO);

        mockMvc.perform(get(PATH)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("circa 0 km")));
    }

    @Test
    @DisplayName("TC_RFGN1_10: la distanza assente è indicata nella pagina")
    void distanzaNonDisponibileVieneMostrata() throws Exception {
        final NeedInLista need =
                new NeedInLista(103L, "Distribuzione acqua", "Assistenza", 2, 8, null);
        doReturn(List.of(need)).when(service).visualizzaNeedAperti(EMAIL_VOLONTARIO);

        mockMvc.perform(get(PATH)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Distanza non disponibile")));
    }

    @Test
    @DisplayName("TC_RFGN1_14: la pagina non espone la posizione del volontario")
    void posizioneVolontarioNonCompareNellHtmlConServizioReale() throws Exception {
        final String posizione = "Via Roma 12345, 84091 Battipaglia";
        final Coordinate coordinateVolontario = new Coordinate(40.0, 15.0);
        final NeedConCoordinate need = new NeedConCoordinate(
                104L,
                "Punto di raccolta",
                "Logistica",
                1,
                4,
                new Coordinate(41.0, 15.0));
        when(utenteDao.findReferencePositionByVolunteerEmail(EMAIL_VOLONTARIO))
                .thenReturn(Optional.of(posizione));
        when(zonaCapDao.findCoordinatesByCap("84091"))
                .thenReturn(Optional.of(coordinateVolontario));
        when(needDao.findOpenNeedsWithCoordinates()).thenReturn(List.of(need));
        mockMvc.perform(get(PATH)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(content().string(allOf(
                        containsString("Punto di raccolta"),
                        not(containsString("Via Roma")),
                        not(containsString("84091")),
                        not(containsString("Battipaglia")))));

        verify(utenteDao).findReferencePositionByVolunteerEmail(EMAIL_VOLONTARIO);
        verify(zonaCapDao).findCoordinatesByCap("84091");
        verify(needDao).findOpenNeedsWithCoordinates();
        verify(service).visualizzaNeedAperti(EMAIL_VOLONTARIO);
    }

    private void verificaErroreDati(final RuntimeException eccezione)
            throws Exception {
        doThrow(eccezione).when(service).visualizzaNeedAperti(EMAIL_VOLONTARIO);

        mockMvc.perform(get(PATH)
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("lista-need"))
                .andExpect(model().attribute("errore", ERRORE_RECUPERO))
                .andExpect(content().string(allOf(
                        containsString(ERRORE_RECUPERO),
                        not(containsString("Nessun Need aperto al momento.")),
                        not(containsString(eccezione.getMessage())))));
    }
}
