package h1;

public class H1_main {

	
    // Modifikatoren: public und static
    // Rückgabetyp: boolean
    // Methodenname: isMirrorArray
    // Parameter: int-Array a, int-Array b
    public static boolean isMirrorArray(int[] a, int[] b) {

        // 1. Wenn die Längen verschieden sind, können sie nicht Spiegelbilder sein
        if (a.length != b.length) {
            return false;
        }

        // 2. Elemente paarweise vergleichen: a[0] mit b[letztes],
        //    a[1] mit b[letztes-1], usw.
        for (int i = 0; i < a.length; i++) {
            int j = b.length - 1 - i;   // "Spiegel-Index" in b

            if (a[i] != b[j]) {
                // Sobald ein Paar nicht übereinstimmt = nicht spiegelbildlich
                return false;
            }
        }

        // 3. Wenn alle Paare übereinstimmen = true
        return true;
    }

    public static void main(String[] args) {

        // Beispiel aus dem Aufgabenblatt
        int[] a = {1, 2, 3, 4};
        int[] b = {4, 3, 2, 1};
        int[] c = {2, 4, 6};
        int[] d = {6, 4, 9};

        System.out.println(isMirrorArray(a, b)); // true
        System.out.println(isMirrorArray(b, a)); // true

        System.out.println(isMirrorArray(a, c)); // false
        System.out.println(isMirrorArray(a, d)); // false
        System.out.println(isMirrorArray(c, d)); // false
    }
}