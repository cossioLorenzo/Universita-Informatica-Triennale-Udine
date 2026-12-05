// Mission: Gestire lo stato e la scadenza di una singola transazione di prestito
import java.time.LocalDate;
import enums.ModalitaFruizione;
import enums.ModalitaFruizione;
import enums.StatoPrestito;
import java.time.temporal.*;
/**
 * MISSION: Rappresentare un prestito di un materiale da parte di un utente
 * * Stato Astratto: Una tupla (utente, materiale, dataInizio, dataScadenza, nomeBiblotecario, stato, modalitaFruizione)
 * Stato concreto: campi privati che memorizzano i valori della tupla
 * INVARIANTI:
 * - utente non nullo
 * - materiale non nullo
 * - dataInizio non nulla e non futura
 * - dataScadenza non nulla e successiva a dataInizio
 * - nomeBiblotecario non nullo e non vuoto
 * - stato non nullo
 * - modalitaFruizione non nulla
 * 
 */
public class Prestito {
    private Utente utente;
    private Materiale materiale;
    private LocalDate dataInizio, dataScadenza;
    private String nomeBiblotecario;
    private StatoPrestito stato;
    private ModalitaFruizione modalitaFruizione;
    /**
     * 
     * @param u
     * @param m
     * @param nomeBiblotecario
     * @param modalitaFruizione
     */
    public Prestito(Utente u, Materiale m, String nomeBiblotecario, ModalitaFruizione modalitaFruizione) {
        this.utente = u;
        this.materiale = m;
        this.nomeBiblotecario = nomeBiblotecario;
        this.dataInizio = LocalDate.now();
        this.stato = StatoPrestito.ATTIVO;
        this.dataScadenza = dataInizio.plusDays(m.getGiorniMassimiPrestito());
        this.modalitaFruizione = modalitaFruizione;
    }
    public long calcolaGiorniRitardo(){
        return ChronoUnit.DAYS.between(this.dataScadenza, LocalDate.now());
    }
    public boolean haSuperatoLaSoglia(int soglia){
        if(this.calcolaGiorniRitardo() >= soglia ){
            return true;
        }
        return false;
    }
    public void estendiScadenza(int giorniExtra){

    }
    public StatoPrestito getStato() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getStato'");
    }
    
}