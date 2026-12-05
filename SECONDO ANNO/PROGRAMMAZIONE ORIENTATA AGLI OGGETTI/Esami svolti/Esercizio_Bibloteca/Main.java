import java.time.LocalDate;
import java.util.*;
import java.util.function.Predicate;
import java.time.temporal.ChronoUnit;
import enums.TipoUtente;
/**
 * MISSION: Classe principale per la gestione della biblioteca
 * 
 */
public class Main {
    public static void main(String[] args) {
        BiblioManager servizio = new BiblioManager();
        Utente utenteUno = new Utente.UtenteBuilder("Lorenzo", "Cossio").withCodiceFiscale("csslnz...")
        .withRinnovoTessera(LocalDate.of(2026,11,12)).withTipoUtente(TipoUtente.STUDENTE).build();
        servizio.registraUtente(utenteUno);
        Materiale matUno = Factory.createMateriale("Il nome della rosa", "Umberto Eco", "Bompiani", 
        LocalDate.of(1980, 10, 1), false, enums.Sezione.NARRATIVA, Arrays.asList("giallo", "storico"));
        servizio.aggiungiMateriale(matUno);
        try{
            Prestito prestitoUno = servizio.creaPrestito("csslnz...", "Il nome della rosa", "Mario Rossi", enums.ModalitaFruizione.DOMICILIARE);
            System.out.println("Prestito creato con successo!");
            servizio.ricercaMateriale(m ->m.getAutore().contains("Eco"));
            System.out.println("Materiale trovato con successo!");
            servizio.effettuaPrestito(matUno, utenteUno, null, null);
        } catch (TesseraNonValidaException | LibroNonDisponibileException e){
            System.out.println(e.getMessage());
        }
    }
}
/**
 * 
 * materiali, utenti, prestito
 * 
 */