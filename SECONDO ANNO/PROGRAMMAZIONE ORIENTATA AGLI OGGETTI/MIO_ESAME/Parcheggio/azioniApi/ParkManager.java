package azioniApi;

import java.time.LocalDateTime;

import Exceptions.InvalidDateException;
import Exceptions.SostaNonEsistenteException;
import Query.Query;
import classi.Sosta;
import util.Pair;
import enums.StatoSosta;

//mission: interfaccia per definire le operazioni richieste
public interface ParkManager{

    //post: aggiunge una sosta alla lista delle soste attive
    void avviaSosta(Sosta s);

    //post: termina anticipatamente una sosta attiva
    //throws SostaNonEsistenteException se la sosta non e' presente
    //throws InvalidDateException se la data di fine e' precedente alla data di inizio
    void terminaAnticipatamente(Sosta s, LocalDateTime dataFine) 
                            throws SostaNonEsistenteException, InvalidDateException;

    //post: controlla la regolarita di una sosta attiva secondo la query
    Pair<StatoSosta, Sosta> regolaritaSosta(Query<Sosta> qry);
    
    //post: genera i rendiconti per tutte le soste terminate
    void generaRendiconti();
    
}
