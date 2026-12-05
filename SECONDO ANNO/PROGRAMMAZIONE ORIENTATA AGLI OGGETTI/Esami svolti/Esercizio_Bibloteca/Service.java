import java.util.List;
/**
 * MISSION: Interfaccia per la gestione della bibloteca
 */
public interface Service {
    public List<Materiale> ricercaMateriale(Query<Materiale> query);
    public void effettuaPrestito(Materiale m, Utente u);
    public List<Prestito> estrarrePrestiti(Query<Prestito> query);
}
