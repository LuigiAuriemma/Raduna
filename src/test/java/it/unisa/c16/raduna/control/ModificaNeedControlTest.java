package it.unisa.c16.raduna.control;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import it.unisa.c16.raduna.config.SecurityConfiguration;
import it.unisa.c16.raduna.model.NeedDaModificare;
import it.unisa.c16.raduna.service.LoginInputValidator;
import it.unisa.c16.raduna.service.ModificaNeedService;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@WebMvcTest(controllers = ModificaNeedControl.class)
@Import({SecurityConfiguration.class, LoginInputValidator.class})
class ModificaNeedControlTest {

    private static final long NEED_ID = 191L;
    private static final String BASE_PATH =
            "/pubblico-amministratore/needs/" + NEED_ID + "/modifica";
    private static final String EMAIL_ADMIN = "amministratore@example.invalid";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ModificaNeedService service;

    @MockitoBean
    private UserDetailsService userDetailsService;

    @Test
    @DisplayName("TC_GN3_1: annulla torna alla lista senza salvare le modifiche")
    void tcGn3Id1AnnullaSenzaSalvare() throws Exception {
        mockMvc.perform(post(BASE_PATH + "/annulla")
                        .with(user(EMAIL_ADMIN).roles("PUBBLICO_AMMINISTRATORE"))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/pubblico-amministratore/needs"));

        verifyNoInteractions(service);
    }

    @Test
    @DisplayName("TC_GN3_21: indietro conserva i dati modificati nel modulo")
    void tcGn3Id21IndietroConservaModifiche() throws Exception {
        final ModificaNeedForm form = new ModificaNeedForm();
        form.setNome("Sgombero fango via Ravegnana");
        form.setIndirizzoIntervento("Via Ravegnana 12, 48018 Faenza");
        form.setDescrizione("Intervento di sgombero del fango.");
        form.setGravita("media");
        form.setCompetenzeRichieste(List.of("Primo soccorso"));
        form.setMezziRichiesti(List.of("Motopompe"));
        form.setNumeroVolontariRichiesti("20");

        final MockHttpSession session = new MockHttpSession();
        session.setAttribute("modificaNeedForm", form);
        session.setAttribute(
                "modificaNeedSummary",
                new NeedDaModificare(
                        NEED_ID,
                        "Allagamento zona Sud",
                        "Sgombero fango via Ravegnana",
                        "Via Ravegnana 12, 48018 Faenza",
                        "48018",
                        "Intervento di sgombero del fango.",
                        "media",
                        List.of("Primo soccorso"),
                        List.of("Motopompe"),
                        20,
                        10,
                        "aperto"));
        session.setAttribute("modificaNeedId", NEED_ID);
        session.setAttribute("modificaNeedEmergencyName", "Allagamento zona Sud");

        final MvcResult result = mockMvc.perform(post(BASE_PATH + "/indietro")
                        .session(session)
                        .with(user(EMAIL_ADMIN).roles("PUBBLICO_AMMINISTRATORE"))
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(view().name("modifica-need"))
                .andReturn();

        assertSame(form, result.getRequest().getSession()
                .getAttribute("modificaNeedForm"));
        verify(service, never()).prepara(anyLong(), anyString(), any());
        verify(service, never()).conferma(anyLong(), anyString(), any());
    }
}
