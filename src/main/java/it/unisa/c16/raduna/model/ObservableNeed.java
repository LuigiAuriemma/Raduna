package it.unisa.c16.raduna.model;

public interface ObservableNeed {

    void attach(NeedObserver observer);

    void detach(NeedObserver observer);

    void notifyObservers();
}
