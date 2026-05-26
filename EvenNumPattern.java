package patterns;

public class EvenNumPattern {

    public static void main(String[] args) {
        int n = 5;

        // Outer loop: rows from 5 down to 1
        for (int i = n; i >= 1; i--) {

            // Inner loop: print numbers from i down to 1
            for (int j = i; j >= 1; j--) {
                System.out.print(j);

                // Print * after every number except the last one
                if (j != 1)
                    System.out.print("*");
            }

            System.out.println();
        }
    }
}