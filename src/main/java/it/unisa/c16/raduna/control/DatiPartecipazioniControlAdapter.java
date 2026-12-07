package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.DettaglioNeed;
import it.unisa.c16.raduna.service.CandidaturaNeedService;
import it.unisa.c16.raduna.service.CheckInNeedService;
import it.unisa.c16.raduna.service.CheckOutNeedService;
import org.springframework.stereotype.Component;

@Component
public class DatiPartecipazioniControlAdapter implements DatiPartecipazioniControl {

    private final CheckInNeedService checkInNeedService;
    private final CheckOutNeedService checkOutNeedService;
    private final CandidaturaNeedService candidaturaNeedService;

    public DatiPartecipazioniControlAdapter(
            final CheckInNeedService checkInNeedService,
            final CheckOutNeedService checkOutNeedService,
            final CandidaturaNeedService candidaturaNeedService) {
        this.checkInNeedService = checkInNeedService;
        this.checkOutNeedService = checkOutNeedService;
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
        checkInNeedService.registraCheckIn(idCandidatura, emailVolontario);
    }

    @Override
    public void registraCheckOut(final long idCandidatura, final String emailVolontario) {
        checkOutNeedService.registraCheckOut(idCandidatura, emailVolontario);
    }
}
