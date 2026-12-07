package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.service.CheckInNeedService;
import org.springframework.stereotype.Component;

@Component
public class DatiPartecipazioniControlAdapter implements DatiPartecipazioniControl {

    private final CheckInNeedService service;

    public DatiPartecipazioniControlAdapter(final CheckInNeedService service) {
        this.service = service;
    }

    @Override
    public void registraCheckIn(final long idCandidatura, final String emailVolontario) {
        service.registraCheckIn(idCandidatura, emailVolontario);
    }
}
