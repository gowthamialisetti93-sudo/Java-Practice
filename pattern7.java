package patterns;

public class pattern7 {

	public static void main(String[] args) {
		int n = 5;
		for (int i = n; i >= 1; i--) {
			for (int j = 1; j <= n; j++) {
				if (j == 1 || i == j || i == n)
					System.out.print("* ");
				else
					System.out.print("  "); 
			}
			System.out.println();
		}
	}
}