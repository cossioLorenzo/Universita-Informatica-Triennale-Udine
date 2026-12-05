package Query;

import java.util.function.Predicate;

//mission: fornisce l'interfaccia per le query
public interface Query<T> extends Predicate<T> {
    @Override
    boolean test(T t);
}
