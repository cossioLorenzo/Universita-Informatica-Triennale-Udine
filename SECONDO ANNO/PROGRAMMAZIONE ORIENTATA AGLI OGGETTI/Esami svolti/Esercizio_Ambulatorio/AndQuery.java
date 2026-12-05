import java.util.function.Predicate;
//classe andquery per filtrare oggetti che soddisfano due predicati
public class AndQuery<T> implements Query<T> {
    private final Predicate<T> left;
    private final Predicate<T> right;
    public AndQuery(Predicate<T> left, Predicate<T> right){
        this.left = left;
        this.right = right;
    }
    @Override
    public boolean test(T t){
        return left.test(t) && right.test(t);
    }
}
