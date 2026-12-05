import java.util.*;
/**
 * MISSION: Classe che rappresenta l'elenco dei prestiti nella biblioteca
 * Stato astratto: un insieme di prestiti
 * Stato concreto: un campo privato che memorizza l'insieme dei prestiti
 */
public class ElencoPrestiti implements Observable{
    private Set<Prestito> prestiti = new HashSet<>();
    private List<Observer> observers = new ArrayList<>();
    /**
     * Metodi per la gestione degli observer
     */
    @Override
    public void addObserver(Observer obs){
        this.observers.add(obs);
    }
    @Override
    public void removeObserver(Observer obs){
        this.observers.remove(obs);
    }
    public void notifyObservers(Prestito prestito){
        for(Observer observer : observers){
            observer.update(prestito);
        }
    }

    public void aggiungiPrestito(Prestito p){
        prestiti.add(p);
    }
    public void rimuoviPrestito(Prestito p){
        prestiti.remove(p);
    }
    public Set<Prestito> getTutti(){
        return this.prestiti;
    }
}
