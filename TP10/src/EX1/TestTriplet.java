package EX1;

public class TestTriplet {
    public static void main(String[] args) {
        Triplet<Integer> tint = new Triplet<>(1, 2, 3);
        tint.affiche();                 // Triplet[1, 2, 3]
        System.out.println("second = " + tint.getSecond());

        Triplet<String> tstr = new Triplet<>("A", "B", "C");
        tstr.affiche();                 // Triplet[A, B, C]

        Triplet<Integer> swapped = tint.swap(1, 2);
        System.out.println("après swap(1,2) : " + swapped);

        Triplet<Integer> t2 = new Triplet<>(2, 1, 3);
        System.out.println("swapped.equals(t2) ? " + swapped.equals(t2)); // true
    }
}
