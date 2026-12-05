package Observer;

import java.util.List;

import classi.Sosta;

//mission: fornisce l'interfaccia dell'osservatore
public interface Observer {
    void update(List<Sosta> s);
}
