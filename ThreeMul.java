package april28;

public class ThreeMul {

	public static void main(String[] args) {
		
		 System.out.println("Using while loop:");
	        int i = 1;
	        while (i <= 10) {
	            int result = 3 * i;
	            if (result % 2 != 0) {
	                System.out.println("3 x " + i + " = " + result);
	            }
	            i++;
	        }

	        System.out.println("\nUsing do-while loop:");
	        int j = 1;
	        do {
	            int result = 3 * j;
	            if (result % 2 != 0) {
	                System.out.println("3 x " + j + " = " + result);
	            }
	            j++;
	        } while (j <= 10);

	        System.out.println("\nUsing for loop:");
	        for (int k = 1; k <= 10; k++) {
	            int result = 3 * k;
	            if (result % 2 != 0) {
	                System.out.println("3 x " + k + " = " + result);
	            }
	        }
	    }
	}

