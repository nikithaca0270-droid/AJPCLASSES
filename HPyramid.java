package Day7;

public class HPyramid {
	public static void main(String[] args) {
		 int rows = 4;

	        for (int i = 1; i <= rows; i++) {
	            for (int s = 1; s <= rows - i; s++) {
	                System.out.print(" ");
	            }

	            // stars
	            for (int j = 1; j <= (2 * i - 1); j++) {
	                if (j == 1 || j == (2 * i - 1) || i == rows) {
	                    System.out.print("*");
	                } else {
	                    System.out.print(" ");
	                }
	            }

	            System.out.println();
	        }

	}
}
