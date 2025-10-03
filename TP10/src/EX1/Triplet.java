package EX1;
import java.util.Objects;


public class Triplet<T> {
    private final T premier;
    private final T second;
    private final T troisieme;

    public Triplet(T premier, T second, T troisieme) {
        this.premier = premier;
        this.second = second;
        this.troisieme = troisieme;
    }

    public T getPremier()   { return premier; }
    public T getSecond()    { return second; }
    public T getTroisieme() { return troisieme; }

    /** affichage lisible */
    public void affiche() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Triplet[" + premier + ", " + second + ", " + troisieme + "]";
    }


    public Triplet<T> swap(int i, int j) {
        if (i == j) return this;
        Object[] a = new Object[] { premier, second, troisieme };
        int i0 = i - 1, j0 = j - 1;
        if (i0 < 0 || i0 > 2 || j0 < 0 || j0 > 2)
            throw new IllegalArgumentException("index doit être 1..3");
        Object tmp = a[i0]; a[i0] = a[j0]; a[j0] = tmp;
        @SuppressWarnings("unchecked")
        T p = (T) a[0]; @SuppressWarnings("unchecked")
        T s = (T) a[1]; @SuppressWarnings("unchecked")
        T t = (T) a[2];
        return new Triplet<>(p, s, t);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Triplet<?> other)) return false;
        return Objects.equals(premier, other.premier)
            && Objects.equals(second, other.second)
            && Objects.equals(troisieme, other.troisieme);
    }

    @Override
    public int hashCode() {
        return Objects.hash(premier, second, troisieme);
    }
}