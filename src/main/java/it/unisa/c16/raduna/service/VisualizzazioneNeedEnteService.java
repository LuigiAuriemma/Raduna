package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.NeedPubblicato;
import it.unisa.c16.raduna.storage.NeedDao;
import it.unisa.c16.raduna.storage.UtenteDao;
import java.util.List;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VisualizzazioneNeedEnteService {

    private final NeedDao needDao;
    private final UtenteDao utenteDao;

    public VisualizzazioneNeedEnteService(
            final NeedDao needDao,
            final UtenteDao utenteDao) {
        this.needDao = needDao;
        this.utenteDao = utenteDao;
    }

    @Transactional(readOnly = true)
    public List<NeedPubblicato> visualizzaNeedPubblicati(final String emailAmministratore) {
        if (emailAmministratore == null || emailAmministratore.isBlank()
                || !utenteDao.existsPublicAdministratorByEmail(emailAmministratore)) {
            throw new AccessDeniedException(
                    "Solo un pubblico amministratore può visualizzare i Need del proprio ente.");
        }

        return List.copyOf(needDao.findPublishedByAdminEmail(emailAmministratore));
    }
}
