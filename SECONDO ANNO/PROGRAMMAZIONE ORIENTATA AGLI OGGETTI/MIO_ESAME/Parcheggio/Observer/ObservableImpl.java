package Observer;

import java.util.ArrayList;
import java.util.List;

//mission: classe astratta che implementa l'interfaccia del Subject. Ha una lista di osservatori
public abstract class ObservableImpl implements Observable { 
    protected List<Observer> observers = new ArrayList<>();
    @Override
    public void addObserver(Observer o) {
        observers.add(o);
    }
}
