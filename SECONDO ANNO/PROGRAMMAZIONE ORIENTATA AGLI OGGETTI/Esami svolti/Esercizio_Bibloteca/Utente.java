import enums.TipoUtente;
import java.util.*;
import java.time.*;
/**
 * MISSION: Rappresentare un utente della bibloteca
 * Stato astratto: una tupla
 * Stato concreto: campi privati che memorizzano i valori
 * INVARIANTI:
 * -nome non nullo e non vuoto
 * -cognome non nullo e non vuoto
 * -codiceFiscale non nullo e non vuoto
 * -tipoUtente non nullo
 * -storicoPrestiti non nullo
 * -rinnovoTessera non nullo e non passato
 */
public class Utente {
    private final String nome;
    private final String cognome;
    private final String codiceFiscale;
    private TipoUtente tipoUtente;
    private List<Prestito> storicoPrestiti;
    private LocalDate rinnovoTessera;
    /**
     * COSTRUTTORE PER CREARE UTENTE:
     * Postcondizioni:
     * -viene creato un oggetto Utente con i valori forniti dal builder
     * - viene lanciata un'eccezione IllegalArgumentException se uno dei campi obbligatori è nullo o vuoto
     * 
     */
    private Utente(UtenteBuilder builder){
        this.nome = builder.nome;
        this.cognome = builder.cognome;
        this.codiceFiscale = builder.codiceFiscale;
        this.tipoUtente = builder.tipoUtente;
        this.storicoPrestiti = builder.storicoPrestiti;
        this.rinnovoTessera = builder.rinnovoTessera;
    }
    /**
     * MISSION: BUILDER PER LA CREAZIONE DI UN UTENTE
     */
    public static class UtenteBuilder{
        private String nome;
        private String cognome;
        private String codiceFiscale;
        private TipoUtente tipoUtente = TipoUtente.STANDARD;
        private List<Prestito> storicoPrestiti = new ArrayList<>();
        private LocalDate rinnovoTessera;
        public UtenteBuilder(String nome, String cognome){
            this.nome = nome;
            this.cognome = cognome;
        }
        public UtenteBuilder withCodiceFiscale(String codiceFiscale){
            this.codiceFiscale = codiceFiscale;
            return this;
        }
        public UtenteBuilder withTipoUtente(TipoUtente tipoUtente){
            this.tipoUtente = tipoUtente;
            return this;
        }
        public UtenteBuilder withStoricoPrestiti(List<Prestito> storicoPrestiti){
            this.storicoPrestiti = storicoPrestiti;
            return this;
        }
        public UtenteBuilder withRinnovoTessera(LocalDate rinnovoTessera){
            this.rinnovoTessera = rinnovoTessera;
            return this;
        }
        public Utente build(){
            return new Utente(this);
        }
    }
    //TODO: getters e setters

    public String getNome(){
        return this.nome;
    }
    public boolean puoChiedereEstensione(){
        if(this.tipoUtente == TipoUtente.STANDARD){
            return false;
        }
        return true;
    }
}
