package it.unisa.c16.raduna.control;

import it.unisa.c16.raduna.model.CoperturaNeed;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class CoperturaNeedControl {

    private static final String ADMIN_COVERAGE_PATH =
            "/pubblico-amministratore/needs/copertura";
    private static final String VOLUNTEER_COVERAGE_PATH =
            "/volontario/needs/{idNeed}/copertura";

    private final DatiNeedControl datiNeedControl;

    public CoperturaNeedControl(final DatiNeedControl datiNeedControl) {
        this.datiNeedControl = datiNeedControl;
    }

    @GetMapping(ADMIN_COVERAGE_PATH)
    public List<CoperturaNeed> visualizzaCoperturaAmministratore(
            final Authentication authentication) {
        return datiNeedControl.visualizzaCoperturaPerAmministratore(
                authentication.getName());
    }

    @GetMapping(VOLUNTEER_COVERAGE_PATH)
    public CoperturaNeed visualizzaCoperturaVolontario(
            @PathVariable("idNeed") final long idNeed) {
        return datiNeedControl.visualizzaCopertura(idNeed)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Need non trovato."));
    }
}
