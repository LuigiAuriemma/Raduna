package it.unisa.c16.raduna.control;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import it.unisa.c16.raduna.config.SecurityConfiguration;
import it.unisa.c16.raduna.service.ChiusuraNeedException;
import it.unisa.c16.raduna.service.ChiusuraNeedService;
import it.unisa.c16.raduna.service.GravitaInattesaException;
import it.unisa.c16.raduna.service.LoginInputValidator;
import it.unisa.c16.raduna.service.VisualizzazioneNeedEnteService;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;

@WebMvcTest(controllers = VisualizzazioneNeedEnteControl.class)
@Import({SecurityConfiguration.class, LoginInputValidator.class})
class VisualizzazioneNeedEnteControlTest {

    private static final long ID_NEED = 10L;
    private static final String EMAIL_AMMINISTRATORE = "admin@example.invalid";
    private static final String NEED_LIST_URL = "/pubblico-amministratore/needs";
    private static final String CHIUSURA_URL = NEED_LIST_URL + "/" + ID_NEED + "/chiudi";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private VisualizzazioneNeedEnteService visualizzazioneService;

    @MockitoBean
    private ChiusuraNeedService chiusuraNeedService;

    @MockitoBean
    private UserDetailsService userDetailsService;

    @Test
    @DisplayName("TC_GN6_1: segnala i volontari senza check-out")
    void segnalaVolontariSenzaCheckout() throws Exception {
        final String messaggio = "Non tutti i volontari hanno effettuato il check-out.";
        doThrow(new ChiusuraNeedException(
                        messaggio,
                        List.of("senza-checkout@example.invalid")))
                .when(chiusuraNeedService)
                .chiudiNeed(ID_NEED, EMAIL_AMMINISTRATORE);

        verificaErroreMostrato(messaggio)
                .andExpect(content().string(
                        containsString("senza-checkout@example.invalid")));
    }

    @Test
    @DisplayName("TC_GN6_3: un errore tecnico mostra un messaggio generale")
    void erroreTecnicoMostraMessaggioGenerale() throws Exception {
        doThrow(new IllegalStateException("Errore di persistenza"))
                .when(chiusuraNeedService)
                .chiudiNeed(ID_NEED, EMAIL_AMMINISTRATORE);

        verificaErroreMostrato(
                "Il Need non è stato chiuso e mantiene lo stato precedente.");
    }

    @Test
    @DisplayName("TC_GN6_4: segnala che la gravita del Need e inattesa")
    void segnalaGravitaInattesa() throws Exception {
        doThrow(new GravitaInattesaException("Gravità del Need non valida: INATTESA."))
                .when(chiusuraNeedService)
                .chiudiNeed(ID_NEED, EMAIL_AMMINISTRATORE);

        verificaErroreMostrato(
                "Il Need non è stato chiuso: il valore della gravità è inatteso.");
    }

    private ResultActions verificaErroreMostrato(
            final String messaggio) throws Exception {
        final MvcResult chiusura = mockMvc.perform(post(CHIUSURA_URL)
                        .with(user(EMAIL_AMMINISTRATORE).roles("PUBBLICO_AMMINISTRATORE"))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl(NEED_LIST_URL))
                .andReturn();
        verify(chiusuraNeedService).chiudiNeed(ID_NEED, EMAIL_AMMINISTRATORE);

        return mockMvc.perform(get(NEED_LIST_URL)
                        .with(user(EMAIL_AMMINISTRATORE).roles("PUBBLICO_AMMINISTRATORE"))
                        .flashAttrs(chiusura.getFlashMap()))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString(messaggio)));
    }
}
