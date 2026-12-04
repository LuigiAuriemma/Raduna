package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.AvvisoPubblicato;
import it.unisa.c16.raduna.storage.AvvisoDao;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VisualizzazioneAvvisiService {

    private final AvvisoDao avvisoDao;

    public VisualizzazioneAvvisiService(final AvvisoDao avvisoDao) {
        this.avvisoDao = avvisoDao;
    }

    @Transactional(readOnly = true)
    public List<AvvisoPubblicato> visualizzaAvvisi() {
        return List.copyOf(avvisoDao.findByEmergenzeAttive());
    }
}
