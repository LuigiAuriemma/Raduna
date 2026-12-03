package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.Candidatura;
import it.unisa.c16.raduna.model.Need;
import java.util.List;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class EmailChiusuraNeedObserver implements NotificaChiusuraNeed {

    private static final String STATO_IN_ATTESA = "In attesa di valutazione";

    private final ApplicationEventPublisher eventPublisher;

    public EmailChiusuraNeedObserver(final ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    @Override
    public void onNeedClosed(final Need need) {
        final List<Candidatura> candidature = need.candidature();
        final List<String> emailPartecipanti = candidature.stream()
                .filter(candidatura -> candidatura.dataOraCheckIn() != null)
                .map(Candidatura::emailVolontario)
                .filter(this::emailPresente)
                .distinct()
                .toList();
        final List<String> emailCandidatureRifiutate = candidature.stream()
                .filter(candidatura -> STATO_IN_ATTESA.equals(candidatura.stato()))
                .filter(candidatura -> candidatura.dataOraCheckIn() == null)
                .filter(candidatura -> candidatura.dataOraCheckIn() == null)
                .map(Candidatura::emailVolontario)
                .filter(this::emailPresente)
                .distinct()
                .toList();

        if (!emailPartecipanti.isEmpty() || !emailCandidatureRifiutate.isEmpty()) {
            eventPublisher.publishEvent(new NeedChiusoEvent(
                    need.idNeed(),
                    need.nome(),
                    emailPartecipanti,
                    emailCandidatureRifiutate));
        }
    }

    private boolean emailPresente(final String email) {
        return email != null && !email.isBlank();
    }
}
