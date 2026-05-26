package patterns;

public class PatternPyramind {

	public static void main(String[] args) {
		
		        int n = 5;
		        char ch = 'A';
		        int num = 1;

		        for (int i = 1; i <= n; i++) {

		            // Print leading spaces
		            for (int s = 1; s <= n - i; s++) {
		                System.out.print("  ");
		            }

		            // Last row: print only letters
		            if (i == n) {
		                for (int j = 1; j <= (2 * n - 1); j++) {
		                    System.out.print(ch + " ");
		                    ch++;
		                }
		            }
		            // First row: print single letter
		            else if (i == 1) {
		                System.out.print(ch);
		                ch++;
		            }
		            // Middle rows
		            else {
		                // Left letter
		                System.out.print(ch + " ");
		                ch++;

		                // Numbers
		                for (int j = 1; j <= (2 * i - 3); j++) {
		                    System.out.print(num + " ");
		                    num++;
		                }

		                // Right letter
		                System.out.print(ch);
		                ch++;
		            }

		            System.out.println();
		        }
		    }


	}

