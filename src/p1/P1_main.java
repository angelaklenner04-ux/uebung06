package p1;

public class P1_main {

    public static int squared(int x) {
        return (x + 1) * (x + 1);
    }

    public static void main(String[] args) {
        System.out.println(squared(8));   // Ausgabe: 81
        System.out.println(squared(-3));  // Ausgabe: 4
    }
}