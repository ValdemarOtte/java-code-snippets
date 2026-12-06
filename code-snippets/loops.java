public class Main {
    public static void main(String[] args) {

        // For loops
        int[] arr = {1, 2, 3, 4, 5, 6};
        System.out.println("For loop");
        for (int i=0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        // While loops
        System.out.println("");
        System.out.println("While loops");
        int sum = 0;
        while (sum <= 12) {
            System.out.println("Sum: " + sum);
            sum = sum + 3;
        }

        // Foreach
        System.out.println("");
        System.out.println("Foreach");
        for (int arr_i : arr) {
            int times_two = arr_i * 2;
            System.out.println(arr_i + ": " + times_two);
        }

        // Break and continue
        System.out.println("");
        System.out.println("Break and continue");
        for (int i=0; i<6; i++) {
            if (i == 2) {
                continue;
            }
            if (i == 4) {
                break;
            }
            System.out.println("Iteration: " + i);
        }

    }
}