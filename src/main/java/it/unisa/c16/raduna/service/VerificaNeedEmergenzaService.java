package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.storage.NeedDao;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VerificaNeedEmergenzaService implements VerificaNeedEmergenza {

    private final NeedDao needDao;

    public VerificaNeedEmergenzaService(final NeedDao needDao) {
        this.needDao = needDao;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean tuttiNeedChiusi(final long idEmergenza) {
        return needDao.countNonClosedByEmergencyId(idEmergenza) == 0;
    }
}
