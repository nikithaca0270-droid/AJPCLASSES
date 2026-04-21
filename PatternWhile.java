package Day6;

public class PatternWhile {

	public static void main(String[] args) {
		int rows = 3;
        int i = 0;

        while (i < rows) {
            int spaces = i;
            int stars = 5 - (2 * i);

            int j = 0;
            while (j < spaces) {
                System.out.print(" ");
                j++;
            }

            int k = 0;
            while (k < stars) {
                System.out.print("*");
                k++;
            }

            System.out.println();
            i++;
        }

	}

}
