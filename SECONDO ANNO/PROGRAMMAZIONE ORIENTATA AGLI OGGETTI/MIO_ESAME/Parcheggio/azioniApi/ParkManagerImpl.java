package azioniApi;

import java.time.LocalDate;
import java.time.LocalDateTime;

import Exceptions.InvalidDateException;
import Exceptions.SostaNonEsistenteException;
import classi.RegistroSosteAttive;
import classi.Sosta;

//mission: classe che implementa le operazioni richieste
public class ParkManagerImpl implements ParkManager{
    private RegistroSosteAttive registroSoste;
    //todocostruttore 
    @Override
    public void avviaSosta(Sosta s) {
        registroSoste.getSoste().add(s);
        s.calcolaImporto();
    }

    @Override
    public void terminaAnticipatamente(Sosta s, LocalDateTime dataFine) throws SostaNonEsistenteException, InvalidDateException {
        //todo controlla se la sosta esiste e se la data e' valida

        registroSoste.getSoste().remove(s);
        s.calcolaImporto(LocalDateTime dataFine);

    }

    @Override
    public Pair<StatoSosta, Sosta> regolaritaSosta(Query<Sosta> qry){
        boolean sostaRegolare = registroSoste.getSoste().stream
                                .filter(qry)
                                .isEmpty();

        //todo controlla se stato è regolare
        //se è cosi ritorna stato e sosta 
        Sosta s = registroSoste.getSoste().stream
                                .filter(qry)
                                .findFirst();
                                
        return Pair.of(StatoSosta.ATTIVO, s);
    }

    @Override
    public void generaRendiconti() {
        //todo genera rendiconti per tutte le soste terminate
    }
    ///todo altri metodi di supporto
}
