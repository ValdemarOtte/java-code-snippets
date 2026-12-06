public class Main {
    public static void main(String[] args) {
        // Som nedestående er det således vi skaber en liste.
        // Bemærk, at det er også mulig at kalde `int[] = arr = new int[X]´.
        // Det særlige ved arrays i Java er, at vi bestemmer længden af arrayen ved angivelse af X i `int[X]´.
        // Dette giver så spørgsmål, hvordan det bliver hånderet,
        // når man har en liste man ikke kender den endelige længde på endnu?
        int[] arr;
        arr = new int[5];
        System.out.println(arr.length);

        arr[0] = 5;
        arr[1] = 10;
        arr[2] = arr[0] + arr[1];

        System.out.println(arr);
        for (int i=0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}