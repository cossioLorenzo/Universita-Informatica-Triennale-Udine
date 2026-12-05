import java.util.function.Predicate;

public interface Query<T> extends Predicate<T> {
    public boolean test(T t);
}
