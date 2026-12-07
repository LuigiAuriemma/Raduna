package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.Coordinate;
import it.unisa.c16.raduna.model.DatiNeedSollecito;
import it.unisa.c16.raduna.model.EsitoInvioSollecito;
import it.unisa.c16.raduna.model.VolontarioSollecito;
import it.unisa.c16.raduna.storage.SollecitoDAO;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

@Service
public class SollecitoRisorseMancantiService {

    private static final String STATO_APERTO = "aperto";
    private static final String DEFAULT_BASE_URL = "http://localhost:8080";
    private static final String NEED_DETAILS_PATH = "/volontario/needs/";
    private static final Logger LOGGER =
            LoggerFactory.getLogger(SollecitoRisorseMancantiService.class);

    private final SollecitoDAO sollecitoDAO;
    private final DistanzaService distanzaService;
    private final ObjectProvider<JavaMailSender> mailSenderProvider;
    private final String hostSmtp;
    private final String indirizzoMittente;
    private final String baseUrl;

    public SollecitoRisorseMancantiService(
            final SollecitoDAO sollecitoDAO,
            final DistanzaService distanzaService,
            final ObjectProvider<JavaMailSender> mailSenderProvider,
            @Value("${spring.mail.host:}") final String hostSmtp,
            @Value("${raduna.mail.from:}") final String indirizzoMittente,
            @Value("${raduna.app.base-url:http://localhost:8080}") final String baseUrl) {
        this.sollecitoDAO = sollecitoDAO;
        this.distanzaService = distanzaService;
        this.mailSenderProvider = mailSenderProvider;
        this.hostSmtp = hostSmtp;
        this.indirizzoMittente = indirizzoMittente;
        this.baseUrl = baseUrl;
    }

    public EsitoInvioSollecito inviaSolleciti(
            final long idNeed,
            final String emailAmministratore) {
        final DatiNeedSollecito need = sollecitoDAO
                .findNeedForAdministrator(idNeed, emailAmministratore)
                .orElseThrow(() -> new AccessDeniedException(
                        "Il Need non appartiene all'ente del pubblico amministratore."));
        if (!STATO_APERTO.equals(need.stato())
                || need.numeroVolontariAssegnati() >= need.numeroVolontariRichiesti()) {
            throw new SollecitoException(
                    "Il sollecito è disponibile solo per Need aperti con risorse mancanti.");
        }

        final List<VolontarioSollecito> volontari =
                sollecitoDAO.findPotentialRecipients(idNeed, emailAmministratore);
        final List<String> destinatari = trovaDestinatariEntroRaggio(need, volontari);
        if (destinatari.isEmpty()) {
            return new EsitoInvioSollecito(0, 0);
        }

        final JavaMailSender mailSender = trovaMailSender();
        int inviati = 0;
        for (final String destinatario : destinatari) {
            final SimpleMailMessage messaggio = new SimpleMailMessage();
            messaggio.setFrom(indirizzoMittente);
            messaggio.setTo(destinatario);
            messaggio.setSubject("Sollecito per risorse mancanti: " + need.nome());
            messaggio.setText(componeTesto(need));
            try {
                mailSender.send(messaggio);
                inviati++;
            } catch (MailException exception) {
                LOGGER.error(
                        "Invio email di sollecito fallito per il Need {}.",
                        idNeed,
                        exception);
            }
        }
        return new EsitoInvioSollecito(destinatari.size(), inviati);
    }

    private List<String> trovaDestinatariEntroRaggio(
            final DatiNeedSollecito need,
            final List<VolontarioSollecito> volontari) {
        if (volontari.isEmpty()) {
            return List.of();
        }

        final Coordinate coordinateNeed = sollecitoDAO.findCoordinatesByCap(need.cap())
                .orElseThrow(() -> new IllegalStateException(
                        "Coordinate del CAP del Need non disponibili."));
        final Set<String> capVolontari = volontari.stream()
                .map(VolontarioSollecito::posizioneRiferimento)
                .map(EstrazioneCap::estrai)
                .flatMap(Optional::stream)
                .collect(Collectors.toSet());
        final Map<String, Coordinate> coordinateVolontari =
                sollecitoDAO.findCoordinatesByCaps(capVolontari);

        return volontari.stream()
                .filter(volontario -> EstrazioneCap.estrai(
                                volontario.posizioneRiferimento())
                        .map(coordinateVolontari::get)
                        .filter(coordinate -> distanzaService.calcolaDistanzaKm(
                                coordinateNeed, coordinate)
                                <= volontario.raggioDisponibilita())
                        .isPresent())
                .map(VolontarioSollecito::email)
                .toList();
    }

    private JavaMailSender trovaMailSender() {
        if (hostSmtp.isBlank() || indirizzoMittente.isBlank()) {
            throw new SollecitoException(
                    "Invio non riuscito: la configurazione email non è disponibile.");
        }
        final JavaMailSender mailSender = mailSenderProvider.getIfAvailable();
        if (mailSender == null) {
            throw new SollecitoException(
                    "Invio non riuscito: il servizio email non è disponibile.");
        }
        return mailSender;
    }

    private String componeTesto(final DatiNeedSollecito need) {
        return """
                Il Need "%s" è ancora aperto e non ha raggiunto il numero di volontari richiesto.

                Luogo dell'intervento: %s
                Se sei disponibile, consulta il Need e invia la tua candidatura:
                %s
                """.formatted(
                need.nome(),
                need.indirizzoIntervento(),
                costruisciLinkNeed(need.idNeed()));
    }

    private String costruisciLinkNeed(final long idNeed) {
        final String urlNormalizzato = baseUrl == null || baseUrl.isBlank()
                ? DEFAULT_BASE_URL
                : baseUrl.trim();
        final String urlConSlashNormalizzati = urlNormalizzato.replaceAll("/+$", "");
        return (urlConSlashNormalizzati.isBlank()
                ? DEFAULT_BASE_URL
                : urlConSlashNormalizzati) + NEED_DETAILS_PATH + idNeed;
    }
}
