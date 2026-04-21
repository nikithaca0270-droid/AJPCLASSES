package Day6;

public class SquarePatternWhile {

	public static void main(String[] args) {
		 int n = 5; // size of square
	        int i = 1;

	        while (i <= n) {
	            int j = 1;

	            while (j <= n) {
	                // Border condition
	                if (i == 1 || i == n || j == 1 || j == n) {
	                    System.out.print("* ");
	                } else {
	                    System.out.print("  "); // space inside
	                }
	                j++;
	            }

	            System.out.println();
	            i++;
	        }

	}

}
