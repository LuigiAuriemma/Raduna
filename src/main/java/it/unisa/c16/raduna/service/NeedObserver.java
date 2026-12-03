package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.Candidatura;
import java.util.List;

public interface NeedObserver extends NotificaChiusuraNeed {

    void onNeedClosed(List<Candidatura> candidature, String gravitaNeed);
}
