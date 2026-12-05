package Observer;

//mission: fornisce l'interfaccia per il Subject nell'Observer pattern
public interface Observable {
    //aggiunge un osservatore alla lista
    void addObserver(Observer o);
    //notifica tutti gli osservatori di un cambiamento
    void notifyObservers();
}
