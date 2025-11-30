package p3;

import java.util.Arrays;

public class P3_main {

    public static void main(String[] args) {

        int[] e = { 1, -4, 10 };
        System.out.println(
                "Input: " + Arrays.toString(e)
                        + "  Out: " + methode(e)
                        + "  korrigiert: " + secondHighestAbs(e));

        int[] f = { };   // zweiter Testfall aus der Vorlesung (leeres Array)
        System.out.println(
                "Input: " + Arrays.toString(f)
                        + "  Out: " + methode(f)
                        + "  korrigiert: " + secondHighestAbs(f));
    }

    // ursprüngliche (fehlerhafte) Methode aus dem Blatt
    public static int methode(int[] a) {
        int max = -1;
        // läuft nicht bis zum Ende
        int k = a.length - 1;
        for (int i = 0; i < k; i++) {
            // vergleicht Elemente auch mit sich selbst und vorherigen
            for (int j = 0; j <= k; j++) {
                if (a[j] > a[i]) {
                    // findet nur größten
                    max = a[j];
                }
            }
        }
        return max;
    }

    // korrigierte Methode: zweitgrößter Betrag
    public static int secondHighestAbs(int[] a) {
        // bei weniger als 2 Elementen existiert kein 2. größtes
        if (a.length < 2) {
            return -1;
        }

        // bestimme Beträge
        int[] absA = new int[a.length];
        for (int i = 0; i < absA.length; i++) {
            absA[i] = abs(a[i]);
        }

        // bestimme betragmäßig (zweitgrößtes) Maximum
        int max = absA[0];
        int max2 = absA[0];
        for (int i = 1; i < a.length; i++) {
            if (absA[i] > max) {
                // anstatt max zu „verwerfen“ wird max gespeichert,
                // wenn neues Maximum gefunden wurde
                max2 = max;
                max = absA[i];
            } else if (absA[i] < max && absA[i] > max2) {
                max2 = absA[i];
            }
        }

        /*
         * falls alle Elemente betragmäßig gleich groß sind,
         * gibt es kein 2. größtes
         */
        if (max == max2) {
            return -1;
        }

        // falls result unverändert in a vorkommt (positiver Wert enthalten),
        // gib es zurück, sonst -result
        for (int i = 0; i < a.length; i++) {
            if (a[i] == max2) {
                return max2;
            }
        }

        return -max2;
    }

    public static int abs(int a) {
        if (a < 0) {
            a = -a;
        }
        return a;
    }
}