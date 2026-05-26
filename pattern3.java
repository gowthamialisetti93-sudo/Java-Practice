package patterns;

public class pattern3 {

	public static void main(String[] args) {
		int n = 5;
		for (int i = n; i>=n; i--) {
			for (int j = 1; j<=n; j++) {
				
					System.out.print(" ");
				 {
					if (j==i||i==1||i==j)
						System.out.print("* ");
					else 
						System.out.print(" ");
					
				}
			}
			System.out.println();
		}

	}

}
