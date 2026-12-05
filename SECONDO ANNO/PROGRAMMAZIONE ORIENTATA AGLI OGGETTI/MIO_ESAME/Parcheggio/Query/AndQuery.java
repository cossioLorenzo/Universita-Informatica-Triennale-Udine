package Query;

import java.util.function.Predicate;

//mission: rappresentare una classe per filtraggio di oggetti che soddisfano due condizioni
public class AndQuery<T> implements Query<T> {
    private final Predicate<T> right;
    private final Predicate<T> left;

    public AndQuery(Predicate<T> right, Predicate<T> left) {
        this.right = right;
        this.left = left;
    }

    @Override
    public boolean test(T t) {
        return right.test(t) && left.test(t);
    }
    
}
