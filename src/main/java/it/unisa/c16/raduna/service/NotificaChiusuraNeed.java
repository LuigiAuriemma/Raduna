package it.unisa.c16.raduna.service;

import it.unisa.c16.raduna.model.Need;
import it.unisa.c16.raduna.model.NeedObserver;

public interface NotificaChiusuraNeed extends NeedObserver {

    void onNeedClosed(Need need);

    @Override
    default void update(final Need need) {
        onNeedClosed(need);
    }
}
