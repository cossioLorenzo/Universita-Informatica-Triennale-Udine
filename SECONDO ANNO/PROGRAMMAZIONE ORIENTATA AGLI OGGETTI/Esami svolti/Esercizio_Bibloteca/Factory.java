import java.time.LocalDate;
import java.util.List;

import enums.ModalitaFruizione;
import enums.Sezione;
//import enums.StatoPrestito;
//import enums.TipoUtente;
/***
 * MISSION: Factory per la creazione di Materiale e Prestito
 */
public class Factory {
    /**public Utente createUtenteSemplice(String nome, String cognome, String codiceFiscale, LocalDate rinnovoTessera) {
        return new Utente.UtenteBuilder()
                .withNome(nome)
                .withCognome(cognome)
                .withCodiceFiscale(codiceFiscale)
                .withRinnovoTessera(rinnovoTessera)
                .build();
    }*/
    public static Materiale createMateriale(String titolo, String autore, String fonteBibliografica, 
        LocalDate dataPubblicazione, boolean soloConsultazione, Sezione sezione, List<String> paroleChiave){
            return new Materiale(titolo, autore, fonteBibliografica, dataPubblicazione, soloConsultazione, sezione, paroleChiave);
        }
    public static Prestito createPrestito(Utente utente, Materiale materiale, String nomeBiblotecario, ModalitaFruizione modalita){
            return new Prestito(utente, materiale, nomeBiblotecario, modalita);
    }
   
}
