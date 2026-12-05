package classi;
import java.time.*;

import enums.StatoSosta;
import enums.ZonaSosta;

//mission: rappresenta una sosta 
//stato astratto: una tupla delle variabili d'istanza che rappresentano una sosta
//stato concreto: campi final per memorizzare gli elementi della tupla
//invariante: Campi non nulli e dataInizio precedente a dataFine
public class Sosta {
    private Veicolo veicolo;
    private final ZonaSosta zonaSosta;
    private LocalDateTime dataInizio;
    private LocalDateTime dataFine;
    private StatoSosta statoSosta;
    //todo costruttore e metodi
}
