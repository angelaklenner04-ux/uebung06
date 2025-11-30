package h2;

public class H2_main {


    // Rückgabetyp: boolean
    // Parameter: zwei int-Arrays a und b
    public static boolean compareArrays(int[] a, int[] b) {

        // 1. Längen vergleichen
        if (a.length != b.length) {
            return false;
        }

        // 2. Elemente an jeder Position vergleichen
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;   // sobald eins verschieden ist = false
            }
        }

        // 3. alles gleich = true
        return true;
    }

    public static void main(String[] args) {

        int[] x1 = {1, 2, 3, 4};
        int[] x2 = {1, 2, 3, 4};
        int[] x3 = {1, 2, 4, 3};
        int[] x4 = {1, 2, 3};
        int[] x5 = { };

        System.out.println(compareArrays(x1, x2)); // true
        System.out.println(compareArrays(x1, x3)); // false
        System.out.println(compareArrays(x1, x4)); // false (andere Länge)
        System.out.println(compareArrays(x5, x5)); // true (beide leer)
    }
}