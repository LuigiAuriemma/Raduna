package it.unisa.c16.raduna.control;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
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
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;

import it.unisa.c16.raduna.config.SecurityConfiguration;
import it.unisa.c16.raduna.model.DettaglioIncarico;
import it.unisa.c16.raduna.service.LoginInputValidator;
import it.unisa.c16.raduna.service.NotificaAssegnazioneService;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.web.server.ResponseStatusException;

@WebMvcTest(controllers = NotificaAssegnazioneControl.class)
@Import({SecurityConfiguration.class, LoginInputValidator.class})
class NotificaAssegnazioneControlTest {

    private static final long ID_CANDIDATURA = 17L;
    private static final String EMAIL_VOLONTARIO = "volontario@example.invalid";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private NotificaAssegnazioneControl control;

    @MockitoBean
    private NotificaAssegnazioneService service;

    @MockitoBean
    private UserDetailsService userDetailsService;

    @Test
    @DisplayName("Una richiesta anonima viene reindirizzata al login")
    void accessoAnonimoVieneReindirizzatoAlLogin() throws Exception {
        mockMvc.perform(get("/volontario/partecipazioni/17"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));

        verifyNoInteractions(service);
    }

    @Test
    @DisplayName("Un pubblico amministratore non può aprire l'incarico")
    void accessoPubblicoAmministratoreVieneNegato() throws Exception {
        mockMvc.perform(get("/volontario/partecipazioni/17")
                        .with(user("admin@example.invalid").roles("PUBBLICO_AMMINISTRATORE")))
                .andExpect(status().isForbidden());

        verifyNoInteractions(service);
    }

    @Test
    @DisplayName("Restituisce 404 per un incarico assente o appartenente ad altri")
    void incaricoNonTrovatoERispostaNotFound() throws Exception {
        when(service.recuperaDettaglioIncarico(17L, EMAIL_VOLONTARIO))
                .thenReturn(Optional.empty());
        when(service.recuperaDettaglioIncarico(18L, EMAIL_VOLONTARIO))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/volontario/partecipazioni/17")
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isNotFound());
        mockMvc.perform(get("/volontario/partecipazioni/18")
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isNotFound());

        verify(service).recuperaDettaglioIncarico(17L, EMAIL_VOLONTARIO);
        verify(service).recuperaDettaglioIncarico(18L, EMAIL_VOLONTARIO);
    }

    @Test
    @DisplayName("Il titolare vede i dettagli e i mezzi del proprio incarico")
    void volontarioTitolareVisualizzaDettaglioConMezzi() throws Exception {
        final DettaglioIncarico incarico = dettaglioIncarico(
                "84017",
                "Positano",
                List.of("Pale", "Stivali antinfortunistici"));
        when(service.recuperaDettaglioIncarico(ID_CANDIDATURA, EMAIL_VOLONTARIO))
                .thenReturn(Optional.of(incarico));

        mockMvc.perform(get("/volontario/partecipazioni/17")
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("incarico"))
                .andExpect(model().attribute("incarico", incarico))
                .andExpect(model().attribute(
                        "indirizzoFormattato",
                        "SS 163 Amalfitana, km 32, 84017, Positano"))
                .andExpect(content().string(allOf(
                        containsString("Frana sulla Statale"),
                        containsString("Intervento per la messa in sicurezza della strada."),
                        containsString("Elevata"),
                        containsString("SS 163 Amalfitana, km 32, 84017, Positano"),
                        containsString("Pale"),
                        containsString("Stivali antinfortunistici"))));

        verify(service).recuperaDettaglioIncarico(ID_CANDIDATURA, EMAIL_VOLONTARIO);
    }

    @Test
    @DisplayName("Il titolare vede il testo senza mezzi e l'indirizzo parziale")
    void volontarioTitolareVisualizzaDettaglioSenzaMezzi() throws Exception {
        final DettaglioIncarico incarico = dettaglioIncarico("", null, List.of());
        when(service.recuperaDettaglioIncarico(ID_CANDIDATURA, EMAIL_VOLONTARIO))
                .thenReturn(Optional.of(incarico));

        mockMvc.perform(get("/volontario/partecipazioni/17")
                        .with(user(EMAIL_VOLONTARIO).roles("VOLONTARIO")))
                .andExpect(status().isOk())
                .andExpect(view().name("incarico"))
                .andExpect(model().attribute(
                        "indirizzoFormattato",
                        "SS 163 Amalfitana, km 32"))
                .andExpect(content().string(allOf(
                        containsString("Nessuna attrezzatura specifica richiesta."),
                        containsString("SS 163 Amalfitana, km 32"),
                        not(containsString("84017")),
                        not(containsString("Positano")),
                        not(containsString(", ,")))));
    }

    @Test
    @DisplayName("Un'authentication null non recupera dati e risponde con 404")
    void authenticationNullVieneGestitaComeIncaricoAssente() {
        when(service.recuperaDettaglioIncarico(ID_CANDIDATURA, null))
                .thenReturn(Optional.empty());

        final ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> control.mostraIncarico(
                        ID_CANDIDATURA,
                        null,
                        new ExtendedModelMap()));

        assertEquals(HttpStatus.NOT_FOUND.value(), exception.getStatusCode().value());
        verify(service).recuperaDettaglioIncarico(ID_CANDIDATURA, null);
    }

    private DettaglioIncarico dettaglioIncarico(
            final String cap,
            final String localita,
            final List<String> mezziRichiesti) {
        return new DettaglioIncarico(
                ID_CANDIDATURA,
                42L,
                "Frana sulla Statale",
                "Intervento per la messa in sicurezza della strada.",
                "Elevata",
                "SS 163 Amalfitana, km 32",
                cap,
                localita,
                mezziRichiesti);
    }
}
