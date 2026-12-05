import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.*;
import enums.ModalitaFruizione;
/**
 * MISSION: Classe che implementa il servizio di gestione della biblioteca
 * 
 */
public class BiblioManager implements Service{
    private List<Materiale> catalogo = new ArrayList<>();
    private Map<String, Utente> utenti = new HashMap<>();
    private ElencoPrestiti archivioPrestiti = new ElencoPrestiti();
    @Override
    public List<Materiale> ricercaMateriale(Query<Materiale> query){
        return catalogo.stream()
        .filter(query)
        .collect(Collectors.toList());
    }  
    public void effettuaPrestito(Materiale m, Utente u, String nomeBiblotecario, ModalitaFruizione modalita) {
        if(!m.isDisponibile()){
            throw new LibroNonDisponibileException("Libro non disponibile");
        }
        if(!u.isTesseraValida()){
            throw new TesseraNonValidaException("Tessera non valida");
        }
        if(nomeBiblotecario == null){
            throw new IllegalArgumentException("Nome biblotecario non può essere vuoto");
        }
        Prestito p = Factory.createPrestito(u,m, nomeBiblotecario, modalita );
        archivioPrestiti.addObserver(p);
    }
    public List<Prestito> estrarrePrestiti(Query<Prestito> query){
        return archivioPrestiti.getTutti().stream()
        .filter(query)
        .collect(Collectors.toList());
    } 
    public void aggiungiMateriale(Materiale m) { catalogo.add(m); }
    public void registraUtente(Utente u) { utenti.put(u.getCodiceFiscale(), u); }
}