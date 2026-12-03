package it.unisa.c16.raduna.service;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import it.unisa.c16.raduna.model.EmailAssegnazioneNotice;
import it.unisa.c16.raduna.storage.NotificaAssegnazioneDAO;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.mail.MailSendException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@ExtendWith(MockitoExtension.class)
class InvioEmailAssegnazioneListenerTest {

    private static final long ID_CANDIDATURA = 17L;
    private static final long ID_NEED = 42L;
    private static final String SMTP_HOST = "smtp.example.invalid";
    private static final String MITTENTE = "raduna@example.invalid";

    @Mock
    private NotificaAssegnazioneDAO notificaAssegnazioneDAO;

    @Mock
    private ObjectProvider<JavaMailSender> mailSenderProvider;

    @Mock
    private JavaMailSender mailSender;

    private InvioEmailAssegnazioneListener listener;

    @BeforeEach
    void setUp() {
        listener = newListener(
                SMTP_HOST,
                MITTENTE,
                "https://raduna.example.invalid",
                "/volontario/incarico/{idCandidatura}");
    }

    @Test
    @DisplayName("Invia i dati dell'incarico, l'attrezzatura e il link configurato")
    void inviaEmailCompletaConUrlBaseConSlashFinale() {
        when(mailSenderProvider.getIfAvailable()).thenReturn(mailSender);
        when(notificaAssegnazioneDAO.findNoticeDataByCandidaturaId(ID_CANDIDATURA))
                .thenReturn(Optional.of(notice(
                        "84017",
                        "Positano",
                        List.of("Pale", "Stivali antinfortunistici"))));
        final InvioEmailAssegnazioneListener listenerConfigurato = newListener(
                SMTP_HOST,
                MITTENTE,
                "https://raduna.example.invalid/",
                "/volontario/incarico/{idCandidatura}/need/{idNeed}");

        listenerConfigurato.inviaEmailAssegnazione(
                new AssegnazioneAccettataEvent(ID_CANDIDATURA));

        final ArgumentCaptor<SimpleMailMessage> messaggioCaptor =
                ArgumentCaptor.forClass(SimpleMailMessage.class);
        verify(mailSender).send(messaggioCaptor.capture());
        final SimpleMailMessage messaggio = messaggioCaptor.getValue();
        assertNotNull(messaggio.getTo());
        assertAll(
                () -> assertEquals(MITTENTE, messaggio.getFrom()),
                () -> assertEquals(
                        "volontario@example.invalid",
                        messaggio.getTo()[0]),
                () -> assertEquals(
                        "Assegnazione incarico: Frana sulla Statale",
                        messaggio.getSubject()),
                () -> assertTrue(messaggio.getText().contains("Frana sulla Statale")),
                () -> assertTrue(messaggio.getText().contains(
                        "SS 163 Amalfitana, km 32, 84017, Positano")),
                () -> assertTrue(messaggio.getText().contains(
                        "Pale, Stivali antinfortunistici")),
                () -> assertTrue(messaggio.getText().contains(
                        "https://raduna.example.invalid/volontario/incarico/17/need/42")));
        verify(notificaAssegnazioneDAO)
                .findNoticeDataByCandidaturaId(ID_CANDIDATURA);
    }

    @Test
    @DisplayName("Indica esplicitamente quando non è richiesta attrezzatura")
    void inviaEmailSenzaMezziRichiesti() {
        when(mailSenderProvider.getIfAvailable()).thenReturn(mailSender);
        when(notificaAssegnazioneDAO.findNoticeDataByCandidaturaId(ID_CANDIDATURA))
                .thenReturn(Optional.of(notice("84017", "Positano", List.of())));

        listener.inviaEmailAssegnazione(
                new AssegnazioneAccettataEvent(ID_CANDIDATURA));

        final ArgumentCaptor<SimpleMailMessage> messaggioCaptor =
                ArgumentCaptor.forClass(SimpleMailMessage.class);
        verify(mailSender).send(messaggioCaptor.capture());
        assertTrue(messaggioCaptor.getValue().getText().contains(
                "Nessuna attrezzatura specifica richiesta."));
    }

    @Test
    @DisplayName("Compone un path relativo e omette CAP e località non disponibili")
    void inviaEmailConBaseUrlVuotoEIndirizzoParziale() {
        when(mailSenderProvider.getIfAvailable()).thenReturn(mailSender);
        when(notificaAssegnazioneDAO.findNoticeDataByCandidaturaId(ID_CANDIDATURA))
                .thenReturn(Optional.of(new EmailAssegnazioneNotice(
                        ID_CANDIDATURA,
                        ID_NEED,
                        "volontario@example.invalid",
                        "Luigi",
                        "Frana sulla Statale",
                        "SS 163 Amalfitana, km 32",
                        "",
                        null,
                        List.of())));
        final InvioEmailAssegnazioneListener listenerConfigurato = newListener(
                SMTP_HOST,
                MITTENTE,
                "",
                "volontario/incarico/{idCandidatura}/{idNeed}");

        listenerConfigurato.inviaEmailAssegnazione(
                new AssegnazioneAccettataEvent(ID_CANDIDATURA));

        final ArgumentCaptor<SimpleMailMessage> messaggioCaptor =
                ArgumentCaptor.forClass(SimpleMailMessage.class);
        verify(mailSender).send(messaggioCaptor.capture());
        final String testo = messaggioCaptor.getValue().getText();
        assertAll(
                () -> assertTrue(testo.contains("Luogo dell'intervento: "
                        + "SS 163 Amalfitana, km 32")),
                () -> assertTrue(testo.contains(
                        "Pagina dell'incarico: /volontario/incarico/17/42")),
                () -> assertFalse(testo.contains("84017")),
                () -> assertFalse(testo.contains("Positano")));
    }

    @Test
    @DisplayName("Non accede a sender o DAO se l'host SMTP è vuoto")
    void ignoraEmailQuandoHostSmtpManca() {
        newListener("", MITTENTE, "", "/incarico/{idCandidatura}")
                .inviaEmailAssegnazione(new AssegnazioneAccettataEvent(ID_CANDIDATURA));

        verifyNoInteractions(mailSenderProvider, notificaAssegnazioneDAO, mailSender);
    }

    @Test
    @DisplayName("Non accede a sender o DAO se il mittente è vuoto")
    void ignoraEmailQuandoMittenteManca() {
        newListener(SMTP_HOST, " ", "", "/incarico/{idCandidatura}")
                .inviaEmailAssegnazione(new AssegnazioneAccettataEvent(ID_CANDIDATURA));

        verifyNoInteractions(mailSenderProvider, notificaAssegnazioneDAO, mailSender);
    }

    @Test
    @DisplayName("Non interroga il DAO se JavaMailSender non è disponibile")
    void ignoraEmailQuandoSenderNonDisponibile() {
        when(mailSenderProvider.getIfAvailable()).thenReturn(null);

        listener.inviaEmailAssegnazione(
                new AssegnazioneAccettataEvent(ID_CANDIDATURA));

        verify(mailSenderProvider).getIfAvailable();
        verifyNoInteractions(notificaAssegnazioneDAO, mailSender);
    }

    @Test
    @DisplayName("Gestisce un errore JDBC senza inviare email")
    void gestisceErroreDelDao() {
        when(mailSenderProvider.getIfAvailable()).thenReturn(mailSender);
        when(notificaAssegnazioneDAO.findNoticeDataByCandidaturaId(ID_CANDIDATURA))
                .thenThrow(new DataAccessResourceFailureException("Errore di test"));

        listener.inviaEmailAssegnazione(
                new AssegnazioneAccettataEvent(ID_CANDIDATURA));

        verify(mailSender, never()).send(any(SimpleMailMessage.class));
    }

    @Test
    @DisplayName("Non invia email quando la candidatura non è presente")
    void ignoraCandidaturaNonTrovata() {
        when(mailSenderProvider.getIfAvailable()).thenReturn(mailSender);
        when(notificaAssegnazioneDAO.findNoticeDataByCandidaturaId(ID_CANDIDATURA))
                .thenReturn(Optional.empty());

        listener.inviaEmailAssegnazione(
                new AssegnazioneAccettataEvent(ID_CANDIDATURA));

        verify(mailSender, never()).send(any(SimpleMailMessage.class));
    }

    @Test
    @DisplayName("Non invia email se l'indirizzo del volontario è null")
    void ignoraEmailVolontarioNulla() {
        when(mailSenderProvider.getIfAvailable()).thenReturn(mailSender);
        when(notificaAssegnazioneDAO.findNoticeDataByCandidaturaId(ID_CANDIDATURA))
                .thenReturn(Optional.of(noticeConEmail(null)));

        listener.inviaEmailAssegnazione(
                new AssegnazioneAccettataEvent(ID_CANDIDATURA));

        verify(mailSender, never()).send(any(SimpleMailMessage.class));
    }

    @Test
    @DisplayName("Non invia email se l'indirizzo del volontario è blank")
    void ignoraEmailVolontarioVuota() {
        when(mailSenderProvider.getIfAvailable()).thenReturn(mailSender);
        when(notificaAssegnazioneDAO.findNoticeDataByCandidaturaId(ID_CANDIDATURA))
                .thenReturn(Optional.of(noticeConEmail(" ")));

        listener.inviaEmailAssegnazione(
                new AssegnazioneAccettataEvent(ID_CANDIDATURA));

        verify(mailSender, never()).send(any(SimpleMailMessage.class));
    }

    @Test
    @DisplayName("Gestisce MailException senza propagarla")
    void gestisceErroreDiInvioEmail() {
        when(mailSenderProvider.getIfAvailable()).thenReturn(mailSender);
        when(notificaAssegnazioneDAO.findNoticeDataByCandidaturaId(ID_CANDIDATURA))
                .thenReturn(Optional.of(notice("84017", "Positano", List.of())));
        doThrow(new MailSendException("Errore SMTP di test"))
                .when(mailSender)
                .send(any(SimpleMailMessage.class));

        listener.inviaEmailAssegnazione(
                new AssegnazioneAccettataEvent(ID_CANDIDATURA));

        verify(mailSender).send(any(SimpleMailMessage.class));
    }

    @Test
    @DisplayName("Invia l'email dopo il commit con fallback abilitato")
    void listenerEConfiguratoDopoIlCommit() throws NoSuchMethodException {
        final Method metodo = InvioEmailAssegnazioneListener.class.getMethod(
                "inviaEmailAssegnazione",
                AssegnazioneAccettataEvent.class);
        final TransactionalEventListener annotazione =
                metodo.getAnnotation(TransactionalEventListener.class);

        assertNotNull(annotazione);
        assertEquals(TransactionPhase.AFTER_COMMIT, annotazione.phase());
        assertTrue(annotazione.fallbackExecution());
    }

    private EmailAssegnazioneNotice notice(
            final String cap,
            final String localita,
            final List<String> mezzi) {
        return new EmailAssegnazioneNotice(
                ID_CANDIDATURA,
                ID_NEED,
                "volontario@example.invalid",
                "Luigi",
                "Frana sulla Statale",
                "SS 163 Amalfitana, km 32",
                cap,
                localita,
                mezzi);
    }

    private EmailAssegnazioneNotice noticeConEmail(final String email) {
        return new EmailAssegnazioneNotice(
                ID_CANDIDATURA,
                ID_NEED,
                email,
                "Luigi",
                "Frana sulla Statale",
                "SS 163 Amalfitana, km 32",
                "84017",
                "Positano",
                List.of());
    }

    private InvioEmailAssegnazioneListener newListener(
            final String hostSmtp,
            final String indirizzoMittente,
            final String baseUrl,
            final String incaricoPath) {
        return new InvioEmailAssegnazioneListener(
                notificaAssegnazioneDAO,
                mailSenderProvider,
                hostSmtp,
                indirizzoMittente,
                baseUrl,
                incaricoPath);
    }
}
