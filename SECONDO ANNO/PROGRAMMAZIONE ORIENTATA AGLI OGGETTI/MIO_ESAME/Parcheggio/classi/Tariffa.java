package classi;

import java.time.LocalDateTime;
import java.util.List;

import enums.ZonaTariffaria;

//mission: rappresenta la tariffa applicata a una sosta

public class Tariffa {
    private Sosta sosta;
    private ZonaTariffaria zona;
    private List<LocalDateTime> giorniEsclusi;
    //todo altri campi, costruttore e metodi
}
