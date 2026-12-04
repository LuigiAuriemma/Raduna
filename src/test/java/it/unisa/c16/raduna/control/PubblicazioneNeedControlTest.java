package it.unisa.c16.raduna.control;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.NeedDaPubblicare;
import it.unisa.c16.raduna.service.PubblicazioneNeedService;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.web.servlet.mvc.support.RedirectAttributesModelMap;

class PubblicazioneNeedControlTest {

    private static final String EMAIL_AMMINISTRATORE = "admin@example.invalid";
    private static final long ID_EMERGENZA = 31L;
    private static final String FORM_SESSION_KEY = "pubblicazioneNeedForm";
    private static final String SUMMARY_SESSION_KEY = "pubblicazioneNeedSummary";

    private PubblicazioneNeedService service;
    private PubblicazioneNeedControl control;
    private Authentication authentication;

    @BeforeEach
    void setUp() {
        service = mock(PubblicazioneNeedService.class);
        control = new PubblicazioneNeedControl(service);
        authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn(EMAIL_AMMINISTRATORE);
    }

    @Test
    @DisplayName("TC_GN2_1: annullamento senza pubblicazione")
    void annullaNonInvocaLaPubblicazione() {
        final MockHttpSession session = new MockHttpSession();
        session.setAttribute(FORM_SESSION_KEY, formValido());

        final String risultato = control.annulla(session);

        assertNotNull(risultato);
        assertTrue(risultato.startsWith("redirect:"));
        verify(service, never()).pubblica(
                eq(EMAIL_AMMINISTRATORE),
                any(PubblicazioneNeedService.NeedPubblicazioneFormData.class));
    }

    @Test
    @DisplayName("TC_GN2_17: ritorno dal riepilogo conserva il modulo e non pubblica")
    void tornaAlModuloConservaIlModuloSenzaPubblicare() {
        final MockHttpSession session = new MockHttpSession();
        final ExtendedModelMap model = new ExtendedModelMap();
        final PubblicazioneNeedForm form = formValido();
        final NeedDaPubblicare need = needValido();
        when(service.prepara(
                eq(EMAIL_AMMINISTRATORE),
                any(PubblicazioneNeedService.NeedPubblicazioneFormData.class)))
                .thenReturn(need);

        control.mostraRiepilogo(
                form, authentication, session, new ExtendedModelMap());
        final String vista = control.tornaAlModulo(
                authentication,
                session,
                model,
                new RedirectAttributesModelMap());

        assertNotNull(vista);
        final PubblicazioneNeedForm formConservato =
                (PubblicazioneNeedForm) session.getAttribute(FORM_SESSION_KEY);
        assertNotNull(formConservato);
        assertEquals(form.getIdEmergenza(), formConservato.getIdEmergenza());
        assertEquals(form.getNome(), formConservato.getNome());
        assertEquals(form.getIndirizzoIntervento(), formConservato.getIndirizzoIntervento());
        assertEquals(form.getDescrizione(), formConservato.getDescrizione());
        assertEquals(form.getGravita(), formConservato.getGravita());
        assertEquals(form.getCompetenzeRichieste(), formConservato.getCompetenzeRichieste());
        assertEquals(form.getMezziRichiesti(), formConservato.getMezziRichiesti());
        assertEquals(
                form.getNumeroVolontariRichiesti(),
                formConservato.getNumeroVolontariRichiesti());
        verify(service).prepara(
                eq(EMAIL_AMMINISTRATORE),
                any(PubblicazioneNeedService.NeedPubblicazioneFormData.class));
        verify(service, never()).pubblica(
                eq(EMAIL_AMMINISTRATORE),
                any(PubblicazioneNeedService.NeedPubblicazioneFormData.class));
    }

    @Test
    @DisplayName("TC_GN2_18: errore di salvataggio senza pubblicazione")
    void erroreSalvataggioNonPubblicaIlNeed() {
        final MockHttpSession session = new MockHttpSession();
        session.setAttribute(FORM_SESSION_KEY, formValido());
        session.setAttribute(SUMMARY_SESSION_KEY, needValido());
        when(service.pubblica(
                eq(EMAIL_AMMINISTRATORE),
                any(PubblicazioneNeedService.NeedPubblicazioneFormData.class)))
                .thenThrow(new DataAccessResourceFailureException("errore di persistenza"));
        final RedirectAttributesModelMap redirectAttributes =
                new RedirectAttributesModelMap();

        final String risultato = control.pubblica(
                authentication,
                session,
                new ExtendedModelMap(),
                redirectAttributes);

        assertNotNull(risultato);
        verify(service).pubblica(
                eq(EMAIL_AMMINISTRATORE),
                any(PubblicazioneNeedService.NeedPubblicazioneFormData.class));
    }

    private PubblicazioneNeedForm formValido() {
        final PubblicazioneNeedForm form = new PubblicazioneNeedForm();
        form.setIdEmergenza(ID_EMERGENZA);
        form.setNome("Soccorso Esondazione Fiume Savio");
        form.setIndirizzoIntervento("Via Ragazzena 12, 48015 Cervia");
        form.setDescrizione(
                "In vista dell’avvenuta esondazione è richiesto supporto");
        form.setGravita("alta");
        form.setCompetenzeRichieste(List.of("Primo soccorso", "Lavoro di squadra"));
        form.setMezziRichiesti(List.of("Sacchi di sabbia", "Motopompe"));
        form.setNumeroVolontariRichiesti("5");
        return form;
    }

    private NeedDaPubblicare needValido() {
        return new NeedDaPubblicare(
                ID_EMERGENZA,
                "Esondazione Fiume Savio",
                "Soccorso Esondazione Fiume Savio",
                "Via Ragazzena 12, 48015 Cervia",
                "48015",
                "In vista dell’avvenuta esondazione è richiesto supporto",
                "alta",
                List.of("Primo soccorso", "Lavoro di squadra"),
                List.of("Sacchi di sabbia", "Motopompe"),
                5);
    }
}
