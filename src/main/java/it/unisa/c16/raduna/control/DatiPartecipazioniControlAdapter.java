package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.DettaglioNeed;
import it.unisa.c16.raduna.service.CandidaturaNeedService;
import it.unisa.c16.raduna.service.CheckInNeedService;
import org.springframework.stereotype.Component;

@Component
public class DatiPartecipazioniControlAdapter implements DatiPartecipazioniControl {

    private final CheckInNeedService service;
    private final CandidaturaNeedService candidaturaNeedService;

    public DatiPartecipazioniControlAdapter(
            final CheckInNeedService service,
            final CandidaturaNeedService candidaturaNeedService) {
        this.service = service;
        this.candidaturaNeedService = candidaturaNeedService;
    }

    @Override
    public DettaglioNeed verificaCandidatura(
            final long idNeed,
            final String emailVolontario) {
        return candidaturaNeedService.verificaCandidatura(idNeed, emailVolontario);
    }

    @Override
    public void registraCandidatura(
            final long idNeed,
            final String emailVolontario) {
        candidaturaNeedService.registraCandidatura(idNeed, emailVolontario);
    }

    @Override
    public void registraCheckIn(final long idCandidatura, final String emailVolontario) {
        service.registraCheckIn(idCandidatura, emailVolontario);
    }
}
