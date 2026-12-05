import java.util.function.*;
/**
 * MISSION: Interfaccia funzionale per la definizione di query generiche
 */
public interface Query<T> extends Predicate<T>{
    boolean test(T item);
}
