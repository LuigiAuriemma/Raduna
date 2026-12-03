package it.unisa.c16.raduna.service;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class InvioEmailChiusuraNeedListener {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(InvioEmailChiusuraNeedListener.class);

    private final ObjectProvider<JavaMailSender> mailSenderProvider;
    private final String hostSmtp;
    private final String indirizzoMittente;

    public InvioEmailChiusuraNeedListener(
            final ObjectProvider<JavaMailSender> mailSenderProvider,
            @Value("${spring.mail.host:}") final String hostSmtp,
            @Value("${raduna.mail.from:}") final String indirizzoMittente) {
        this.mailSenderProvider = mailSenderProvider;
        this.hostSmtp = hostSmtp;
        this.indirizzoMittente = indirizzoMittente;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void inviaEmailChiusuraNeed(final NeedChiusoEvent event) {
        if (event.emailPartecipanti().isEmpty()
                && event.emailCandidatureRifiutate().isEmpty()) {
            return;
        }
        if (hostSmtp.isBlank() || indirizzoMittente.isBlank()) {
            LOGGER.error(
                    "Invio email per il Need {} non eseguito: configurazione SMTP incompleta.",
                    event.idNeed());
            return;
        }

        final JavaMailSender mailSender = mailSenderProvider.getIfAvailable();
        if (mailSender == null) {
            LOGGER.error(
                    "Invio email per il Need {} non eseguito: JavaMailSender non disponibile.",
                    event.idNeed());
            return;
        }

        inviaMessaggi(
                mailSender,
                event.idNeed(),
                event.nomeNeed(),
                event.emailPartecipanti(),
                "Grazie per aver partecipato al Need",
                "Grazie per aver partecipato al Need \"%s\".".formatted(event.nomeNeed()),
                "ringraziamento");
        inviaMessaggi(
                mailSender,
                event.idNeed(),
                event.nomeNeed(),
                event.emailCandidatureRifiutate(),
                "Esito della candidatura al Need",
                "La tua candidatura al Need \"%s\" è stata rifiutata automaticamente "
                        .formatted(event.nomeNeed())
                        + "perché il Need è stato chiuso.",
                "rifiuto candidatura");
    }

    private void inviaMessaggi(
            final JavaMailSender mailSender,
            final long idNeed,
            final String nomeNeed,
            final List<String> destinatari,
            final String oggetto,
            final String testo,
            final String tipoNotifica) {
        for (final String destinatario : destinatari) {
            final SimpleMailMessage messaggio = new SimpleMailMessage();
            messaggio.setFrom(indirizzoMittente);
            messaggio.setTo(destinatario);
            messaggio.setSubject(oggetto + ": " + nomeNeed);
            messaggio.setText(testo);
            try {
                mailSender.send(messaggio);
            } catch (MailException exception) {
                LOGGER.error(
                        "Invio email di {} fallito per il Need {}.",
                        tipoNotifica,
                        idNeed,
                        exception);
            }
        }
    }
}
