package Factory;
import java.time.LocalDateTime;

import classi.Sosta;
import classi.Veicolo;
import enums.StatoSosta;
import enums.TipoVeicolo;
import enums.ZonaSosta;

//mission: factory per la creazione di oggetti delle classi Veicolo e Sosta
public class Factory {
    public static Sosta createSosta(Veicolo veicolo, ZonaSosta zona, 
        StatoSosta stato, LocalDateTime inizio, LocalDateTime fine) {
        return new Sosta(veicolo, zona, stato, inizio, fine);
    }
    //todo createVeicolo
}
