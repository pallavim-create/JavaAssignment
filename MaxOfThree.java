package april28;

public class MaxOfThree {

	public static void main(String[] args) {
		
		        int a = 25;
		        int b = 42;
		        int c = 17;

		        int max;

		        // Using if-else to find the maximum
		        if (a >= b && a >= c) {
		            max = a;
		        } else if (b >= a && b >= c) {
		            max = b;
		        } else {
		            max = c;
		        }

		        System.out.println("Maximum value is: " + max);
		    }
		

	}


