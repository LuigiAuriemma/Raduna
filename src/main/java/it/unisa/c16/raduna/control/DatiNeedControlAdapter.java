package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.CoperturaNeed;
import it.unisa.c16.raduna.service.AggiornamentoCoperturaNeedService;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class DatiNeedControlAdapter implements DatiNeedControl {

    private final AggiornamentoCoperturaNeedService service;

    public DatiNeedControlAdapter(final AggiornamentoCoperturaNeedService service) {
        this.service = service;
    }

    @Override
    public void registraApprovazioneCandidatura(final long idNeed) {
        service.registraApprovazioneCandidatura(idNeed);
    }

    @Override
    public void registraAnnullamentoAssegnazione(final long idNeed) {
        service.registraAnnullamentoAssegnazione(idNeed);
    }

    @Override
    public Optional<CoperturaNeed> visualizzaCopertura(final long idNeed) {
        return service.visualizzaCopertura(idNeed);
    }

    @Override
    public List<CoperturaNeed> visualizzaCoperturaPerAmministratore(
            final String emailAmministratore) {
        return service.visualizzaCoperturaPerAmministratore(emailAmministratore);
    }
}
