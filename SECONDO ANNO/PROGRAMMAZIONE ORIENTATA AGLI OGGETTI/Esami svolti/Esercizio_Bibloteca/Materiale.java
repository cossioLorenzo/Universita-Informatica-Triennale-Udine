import enums.Sezione;
import java.time.*;
import java.util.*;
// Mission: Rappresentare un oggetto generico della biblioteca 
/**
 * Stato Astratto: Una tupla (titolo, autore, fonteBibliografica, dataPubblicazione, soloConsultazione, sezione, paroleChiave)
 * Stato concreto: campi privati che memorizzano i valori della tupla
 * INVARIANTI:
 * - titolo non nullo e non vuoto
 * - autore non nullo e non vuoto
 * - fonteBibliografica non nullo e non vuoto
 * - dataPubblicazione non nulla e non futura
 * - paroleChiave non nulla
 * 
 * 
*/
public class Materiale{
    private String titolo;
    private String autore;
    private String fonteBibliografica;
    private LocalDate dataPubblicazione;
    private boolean soloConsultazione;
    private Sezione sezione;
    private List<String> paroleChiave;
    public Materiale(String titolo, String autore, String fonteBibliografica,LocalDate dataPubblicazione, 
        boolean soloConsultazione, Sezione sezione, List<String> paroleChiave){
            this.titolo = titolo;
            this.autore = autore;
            this.fonteBibliografica = fonteBibliografica;
            this.dataPubblicazione = dataPubblicazione;
            this.soloConsultazione = soloConsultazione;
            this.sezione = sezione;
            this.paroleChiave = paroleChiave;
    }
    // Metodo Mission: Fornisce la logica base di ricerca
    public int getGiorniMassimiPrestito(){
        return 30;
    }
    public boolean isDisponibile(){
        
    }

}