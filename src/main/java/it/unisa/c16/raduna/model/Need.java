package it.unisa.c16.raduna.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Need implements ObservableNeed {

    private static final String STATO_APERTO = "aperto";
    private static final String STATO_COPERTO = "coperto";
    private static final String STATO_CHIUSO = "chiuso";

    private final NeedPubblicato dati;
    private final List<Candidatura> candidature;
    private final List<NeedObserver> observers;
    private String stato;

    public Need(final NeedPubblicato dati, final List<Candidatura> candidature) {
        this.dati = Objects.requireNonNull(dati);
        this.candidature = List.copyOf(candidature);
        this.stato = dati.stato();
        observers = new ArrayList<>();
    }

    public long idNeed() {
        return dati.idNeed();
    }

    public String nome() {
        return dati.nome();
    }

    public String gravita() {
        return dati.gravita();
    }

    public String stato() {
        return stato;
    }

    public List<Candidatura> candidature() {
        return candidature;
    }

    @Override
    public void attach(final NeedObserver observer) {
        final NeedObserver observerVerificato = Objects.requireNonNull(observer);
        if (!observers.contains(observerVerificato)) {
            observers.add(observerVerificato);
        }
    }

    @Override
    public void detach(final NeedObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (final NeedObserver observer : List.copyOf(observers)) {
            observer.update(this);
        }
    }

    public void chiudiNeed() {
        if (!STATO_APERTO.equals(stato) && !STATO_COPERTO.equals(stato)) {
            throw new IllegalStateException("Solo un Need attivo può essere chiuso.");
        }
        stato = STATO_CHIUSO;
        notifyObservers();
    }
}
