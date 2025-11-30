package p2;

public class P2_main {

    public static boolean pairwiseDifferent(int[] someNumbers) {

        for (int i = 0; i < someNumbers.length; i++) {
            // j startet bei i+1, damit man nicht mit sich selbst vergleicht
            for (int j = i + 1; j < someNumbers.length; j++) {
                // Wenn zwei Werte gleich sind → nicht paarweise verschieden
                if (someNumbers[i] == someNumbers[j]) {
                    return false;
                }
            }
        }

        // Wenn keine zwei Zahlen gleich waren → true
        return true;
    }

    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3, 4};  // keine Duplikate
        int[] arr2 = {1, 2, 2, 4};  // 2 kommt doppelt vor

        System.out.println(pairwiseDifferent(arr1)); // true
        System.out.println(pairwiseDifferent(arr2)); // false
    }
}