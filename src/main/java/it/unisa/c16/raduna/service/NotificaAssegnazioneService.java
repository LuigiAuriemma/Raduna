package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.DettaglioIncarico;
import it.unisa.c16.raduna.storage.NotificaAssegnazioneDAO;
import java.util.Optional;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class NotificaAssegnazioneService {

    private final ApplicationEventPublisher eventPublisher;
    private final NotificaAssegnazioneDAO notificaAssegnazioneDAO;

    public NotificaAssegnazioneService(
            final ApplicationEventPublisher eventPublisher,
            final NotificaAssegnazioneDAO notificaAssegnazioneDAO) {
        this.eventPublisher = eventPublisher;
        this.notificaAssegnazioneDAO = notificaAssegnazioneDAO;
    }

    public void notificaAssegnazione(final long idCandidatura) {
        if (idCandidatura <= 0) {
            throw new IllegalArgumentException("L'ID della candidatura deve essere positivo.");
        }
        eventPublisher.publishEvent(new AssegnazioneAccettataEvent(idCandidatura));
    }

    public Optional<DettaglioIncarico> recuperaDettaglioIncarico(
            final long idCandidatura,
            final String emailVolontario) {
        if (idCandidatura <= 0 || emailVolontario == null || emailVolontario.isBlank()) {
            return Optional.empty();
        }
        return notificaAssegnazioneDAO.findIncaricoByCandidaturaIdAndVolontario(
                idCandidatura,
                emailVolontario.trim());
    }
}
