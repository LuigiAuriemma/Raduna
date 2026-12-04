package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.EmergenzaGestita;
import it.unisa.c16.raduna.storage.EmergenzaDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import java.util.List;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VisualizzazioneEmergenzeEnteService {

    private final EmergenzaDao emergenzaDao;
    private final UtenteDao utenteDao;

    public VisualizzazioneEmergenzeEnteService(
            final EmergenzaDao emergenzaDao,
            final UtenteDao utenteDao) {
        this.emergenzaDao = emergenzaDao;
        this.utenteDao = utenteDao;
    }

    @Transactional(readOnly = true)
    public List<EmergenzaGestita> visualizzaEmergenze(final String emailAmministratore) {
        if (emailAmministratore == null || emailAmministratore.isBlank()
                || !utenteDao.existsPublicAdministratorByEmail(emailAmministratore)) {
            throw new AccessDeniedException(
                    "Solo un pubblico amministratore può visualizzare le proprie emergenze.");
        }

        return List.copyOf(
                emergenzaDao.findManagedWithNeedsByAdminEmail(emailAmministratore));
    }
}
