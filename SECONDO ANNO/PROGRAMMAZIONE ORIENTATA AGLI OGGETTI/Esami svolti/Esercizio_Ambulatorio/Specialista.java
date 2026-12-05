import java.util.Set;
import java.util.Map;
public class Specialista extends Persona{
    AreaSpecialita campoSpecialista;
    Set<GiorniSettimana> giorniDisponibilita;
    Map<GiorniSettimana, OrarioTurni> turniLavoro;
}