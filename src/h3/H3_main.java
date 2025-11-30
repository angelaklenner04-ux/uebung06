package h3;

public class H3_main {

  
    // Modifikatoren: public und static
    // Rückgabetyp: boolean
    // Methodenname: compareArraysVal
    // Übergabeparameter: int-Array a, int-Array b
    public static boolean compareArraysVal(int[] a, int[] b) {

        // 1. Wenn die Längen unterschiedlich sind, können sie nicht
        //    die gleichen Werte gleich oft enthalten
        if (a.length != b.length) {
            return false;
        }

        // 2. Für jede Zahl aus a prüfen:
        //    Kommt sie in a genauso oft vor wie in b?
        for (int i = 0; i < a.length; i++) {

            int value = a[i];                   // aktuelle Zahl
            int countA = countValue(a, value);  // Häufigkeit in a
            int countB = countValue(b, value);  // Häufigkeit in b

            if (countA != countB) {
                // sobald sich eine Häufigkeit unterscheidet = false
                return false;
            }
        }

        // 3. Wenn alle Häufigkeiten gleich waren = true
        return true;
    }

    // Hilfsmethode: zählt, wie oft "value" im Array arr vorkommt
    public static int countValue(int[] arr, int value) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        // Beispiel aus dem Blatt (typische Kombis)
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 4};
        int[] c = {1, 3, 2};
        int[] d = {1, 2};
        int[] e = {1, 2, 3};
        int[] f = {1, 1, 2};

        System.out.println(compareArraysVal(a, c)); // true (gleiche Werte, gleich oft)
        System.out.println(compareArraysVal(a, e)); // true
        System.out.println(compareArraysVal(c, e)); // true

        System.out.println(compareArraysVal(a, b)); // false
        System.out.println(compareArraysVal(a, d)); // false (andere Länge)
        System.out.println(compareArraysVal(a, f)); // false (andere Häufigkeiten)

        System.out.println(compareArraysVal(a, a)); // true (gleiches Array zweimal)
    }
}