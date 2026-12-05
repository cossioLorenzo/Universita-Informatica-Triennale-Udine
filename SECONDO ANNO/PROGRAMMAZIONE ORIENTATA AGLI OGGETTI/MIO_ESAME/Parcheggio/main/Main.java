package main;

import azioniApi.ParkManager;
import azioniApi.ParkManagerImpl;
import classi.Sosta;
import classi.Veicolo;
import enums.StatoSosta;
import enums.TipoVeicolo;
import enums.ZonaSosta;
import Exceptions.SostaNonEsistenteException;
import Factory.Factory;
import Query.AndQuery;
import Query.Query;
import utils.Pair;

public class Main{
    public static void main(String[] args) {
        ParkManager service = new ParkManagerImpl();
        Veicolo vUno = Factory.createVeicolo("ss123ab",TipoVeicolo.CICLOMOTORE);
        //todo altri veicoli
        Sosta sUno = Factory.createSosta(vUno, ZonaSosta.STRUTTURA);
        //todo altre soste
        Query<Sosta> qryTarga = s -> s.getVeicolo().getTarga().equals("ab102cg");
        Query<Sosta> qryData = s ->s.getData().equals(LocalDateTime.of(2026,01,19,8,0));
        Query<Sosta> complexQry = new AndQuery<>(qryTarga,qryData);
        //todo altre query piu complesse
        try{
            service.avviaSosta(sUno);
            service.terminaAnticipatamente(sDue);
            Pair<StatoSosta, Sosta> regolaritaSosta = service.regolaritaSosta(complexQry);
            service.generaRendiconti();
        }catch(SostaNonEsistenteException snee){
            System.out.println(snee.getMessage());
        }catch(InvalidDateException ide){
            //todo gestione eccezione
        }
    } 
}
