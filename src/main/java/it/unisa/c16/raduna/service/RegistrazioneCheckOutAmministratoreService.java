package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.storage.CandidaturaDAO;
import it.unisa.c16.raduna.storage.UtenteDao;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegistrazioneCheckOutAmministratoreService {

    private final CandidaturaDAO candidaturaDAO;
    private final UtenteDao utenteDao;
    private final VerificaCheckOutNeed verificaCheckOutNeed;

    public RegistrazioneCheckOutAmministratoreService(
            final CandidaturaDAO candidaturaDAO,
            final UtenteDao utenteDao,
            final VerificaCheckOutNeed verificaCheckOutNeed) {
        this.candidaturaDAO = candidaturaDAO;
        this.utenteDao = utenteDao;
        this.verificaCheckOutNeed = verificaCheckOutNeed;
    }

    @Transactional
    public EsitoVerificaCheckOutNeed registraCheckOut(
            final long idNeed,
            final long idCandidatura,
            final String emailAmministratore) {
        if (emailAmministratore == null || emailAmministratore.isBlank()
                || !utenteDao.existsPublicAdministratorByEmail(emailAmministratore)) {
            throw new AccessDeniedException(
                    "Solo un pubblico amministratore può registrare il check-out.");
        }
        if (idNeed <= 0 || idCandidatura <= 0
                || candidaturaDAO.registraCheckOutAmministratore(
                        idCandidatura, idNeed, emailAmministratore) != 1) {
            throw new RegistrazioneCheckOutException(
                    "Il check-out non è stato registrato: la candidatura non è "
                            + "idonea o il Need non appartiene al tuo ente.");
        }
        return verificaCheckOutNeed.verificaCheckOutNeed(idNeed);
    }
}
