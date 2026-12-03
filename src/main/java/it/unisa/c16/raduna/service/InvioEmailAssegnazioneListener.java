package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.EmailAssegnazioneNotice;
import it.unisa.c16.raduna.storage.NotificaAssegnazioneDAO;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class InvioEmailAssegnazioneListener {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(InvioEmailAssegnazioneListener.class);

    private final NotificaAssegnazioneDAO notificaAssegnazioneDAO;
    private final ObjectProvider<JavaMailSender> mailSenderProvider;
    private final String hostSmtp;
    private final String indirizzoMittente;
    private final String baseUrl;
    private final String incaricoPath;

    public InvioEmailAssegnazioneListener(
            final NotificaAssegnazioneDAO notificaAssegnazioneDAO,
            final ObjectProvider<JavaMailSender> mailSenderProvider,
            @Value("${spring.mail.host:}") final String hostSmtp,
            @Value("${raduna.mail.from:}") final String indirizzoMittente,
            @Value("${raduna.app.base-url:}") final String baseUrl,
            @Value("${raduna.app.incarico-path:/volontario/partecipazioni/{idCandidatura}}")
            final String incaricoPath) {
        this.notificaAssegnazioneDAO = notificaAssegnazioneDAO;
        this.mailSenderProvider = mailSenderProvider;
        this.hostSmtp = hostSmtp;
        this.indirizzoMittente = indirizzoMittente;
        this.baseUrl = baseUrl;
        this.incaricoPath = incaricoPath;
    }

    @TransactionalEventListener(
            phase = TransactionPhase.AFTER_COMMIT,
            fallbackExecution = true)
    public void inviaEmailAssegnazione(final AssegnazioneAccettataEvent event) {
        if (hostSmtp.isBlank() || indirizzoMittente.isBlank()) {
            LOGGER.error(
                    "Invio email per la candidatura {} non eseguito: configurazione SMTP "
                            + "incompleta.",
                    event.idCandidatura());
            return;
        }

        final JavaMailSender mailSender = mailSenderProvider.getIfAvailable();
        if (mailSender == null) {
            LOGGER.error(
                    "Invio email per la candidatura {} non eseguito: JavaMailSender "
                            + "non disponibile.",
                    event.idCandidatura());
            return;
        }

        final EmailAssegnazioneNotice notice;
        try {
            notice = notificaAssegnazioneDAO
                    .findNoticeDataByCandidaturaId(event.idCandidatura())
                    .orElse(null);
        } catch (DataAccessException exception) {
            LOGGER.error(
                    "Recupero dei dati per la candidatura {} non riuscito.",
                    event.idCandidatura(),
                    exception);
            return;
        }
        if (notice == null) {
            LOGGER.error(
                    "Invio email per la candidatura {} non eseguito: dati "
                            + "dell'assegnazione non trovati.",
                    event.idCandidatura());
            return;
        }
        if (notice.emailVolontario() == null || notice.emailVolontario().isBlank()) {
            LOGGER.error(
                    "Invio email per la candidatura {} non eseguito: email del "
                            + "volontario non disponibile.",
                    event.idCandidatura());
            return;
        }

        final SimpleMailMessage messaggio = new SimpleMailMessage();
        messaggio.setFrom(indirizzoMittente);
        messaggio.setTo(notice.emailVolontario());
        messaggio.setSubject("Assegnazione incarico: " + notice.nomeNeed());
        messaggio.setText(componeTesto(notice));
        try {
            mailSender.send(messaggio);
        } catch (MailException exception) {
            LOGGER.error(
                    "Invio email di assegnazione fallito per la candidatura {}.",
                    event.idCandidatura(),
                    exception);
        }
    }

    private String componeTesto(final EmailAssegnazioneNotice notice) {
        final String mezzi = notice.mezziRichiesti().isEmpty()
                ? "Nessuna attrezzatura specifica richiesta."
                : String.join(", ", notice.mezziRichiesti());
        return """
                La tua candidatura è stata accettata e ti è stato assegnato un incarico.

                Need: %s
                Luogo dell'intervento: %s
                Attrezzatura e mezzi necessari: %s
                Pagina dell'incarico: %s
                """.formatted(
                notice.nomeNeed(),
                formattaIndirizzo(notice),
                mezzi,
                costruisciLink(notice));
    }

    private String formattaIndirizzo(final EmailAssegnazioneNotice notice) {
        final List<String> partiIndirizzo = new ArrayList<>();
        aggiungiSePresente(partiIndirizzo, notice.indirizzoIntervento());
        aggiungiSePresente(partiIndirizzo, notice.cap());
        aggiungiSePresente(partiIndirizzo, notice.localita());
        return String.join(", ", partiIndirizzo);
    }

    private void aggiungiSePresente(final List<String> parti, final String valore) {
        if (valore != null && !valore.isBlank()) {
            parti.add(valore);
        }
    }

    private String costruisciLink(final EmailAssegnazioneNotice notice) {
        String path = incaricoPath
                .replace("{idCandidatura}", Long.toString(notice.idCandidatura()))
                .replace("{idNeed}", Long.toString(notice.idNeed()));
        if (!path.startsWith("/")) {
            path = "/" + path;
        }

        final String urlNormalizzato = baseUrl.trim().replaceAll("/+$", "");
        return urlNormalizzato + path;
    }
}
