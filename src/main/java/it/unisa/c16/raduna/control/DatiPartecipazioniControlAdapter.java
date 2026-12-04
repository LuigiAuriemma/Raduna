package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.service.CheckInNeedService;
import it.unisa.c16.raduna.service.CheckOutNeedService;
import org.springframework.stereotype.Component;

@Component
public class DatiPartecipazioniControlAdapter implements DatiPartecipazioniControl {

    private final CheckInNeedService checkInNeedService;
    private final CheckOutNeedService checkOutNeedService;

    public DatiPartecipazioniControlAdapter(
            final CheckInNeedService checkInNeedService,
            final CheckOutNeedService checkOutNeedService) {
        this.checkInNeedService = checkInNeedService;
        this.checkOutNeedService = checkOutNeedService;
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
