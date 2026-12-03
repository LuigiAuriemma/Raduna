package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.EmergenzaAttivaConNeed;
import it.unisa.c16.raduna.storage.VisualizzazioneEmergenzeAttiveDAO;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VisualizzazioneEmergenzeAttiveService {

    private final VisualizzazioneEmergenzeAttiveDAO dao;

    public VisualizzazioneEmergenzeAttiveService(
            final VisualizzazioneEmergenzeAttiveDAO dao) {
        this.dao = dao;
    }

    @Transactional(readOnly = true)
    public List<EmergenzaAttivaConNeed> visualizzaEmergenzeAttive() {
        return List.copyOf(dao.findEmergenzeAttiveConNeedAperti());
    }
}
