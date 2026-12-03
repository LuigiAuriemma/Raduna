package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.Need;
import it.unisa.c16.raduna.storage.CandidaturaDAO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RifiutoCandidatureNeedObserver implements NotificaChiusuraNeed {

    private final CandidaturaDAO candidaturaDAO;

    public RifiutoCandidatureNeedObserver(final CandidaturaDAO candidaturaDAO) {
        this.candidaturaDAO = candidaturaDAO;
    }

    @Override
    @Transactional
    public void onNeedClosed(final Need need) {
        candidaturaDAO.rejectPendingByNeed(need.idNeed());
    }
}
