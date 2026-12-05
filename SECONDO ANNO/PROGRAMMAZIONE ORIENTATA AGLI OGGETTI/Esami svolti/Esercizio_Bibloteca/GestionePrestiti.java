import java.util.*;

import enums.StatoPrestito;
/**
 * MISSION: Classe per la gestione dei prestiti che implementa l'interfaccia Observer
 * 
 */
public class GestionePrestiti implements Observer{
    @Override
    public void update(ElencoPrestiti elencoPrestiti){
        displayPrestitoInfo(elencoPrestiti);
    }
    public void displayPrestitoInfo(ElencoPrestiti elencoPrestiti){
        List<Prestito> prestiti = new ArrayList<>(elencoPrestiti.getTutti());
        System.out.println("Prestiti attivi");;
        displayPrestito(prestiti, StatoPrestito.ATTIVO);
    }
    public void displayPrestito(List<Prestito> prestiti, StatoPrestito stato){
        prestiti.stream()
        .filter(p ->p.getStato() == stato)
        .forEach(prestito -> System.out.println(prestito));
    }
}
