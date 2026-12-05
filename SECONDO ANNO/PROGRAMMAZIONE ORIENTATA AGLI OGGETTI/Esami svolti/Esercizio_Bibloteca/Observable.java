/**
 * MISSION: Interfaccia per il Subject nel pattern Observer
 */
public interface Observable {
    public void addObserver(Observer o);
    public void removeObserver(Observer o);
    public void notifyObservers(Prestito prestito);
}
