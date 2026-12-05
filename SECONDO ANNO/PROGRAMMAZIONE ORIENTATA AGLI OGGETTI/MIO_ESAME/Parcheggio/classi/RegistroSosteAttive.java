package classi;

import java.util.List;
import java.util.Observer;

import Observer.ObservableImpl;

//mission: rappresentare la lista delle soste attive

public class RegistroSosteAttive extends ObservableImpl{
    private List<Sosta> registroSoste;
    //todo costruttore e metodi
    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(this);
        }
    }
}
