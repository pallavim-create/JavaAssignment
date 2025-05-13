package april28;

public class ArraySum {

	
		
		    public static int sumArray(int[] arr, int index) {
		        if (index == arr.length) {
		            return 0;
		        }
		        return arr[index] + sumArray(arr, index + 1);
		    }

		    public static void main(String[] args) {
		        int[] numbers = {5, 10, 15, 20, 25}; 

		        int total = sumArray(numbers, 0);
		        System.out.println("Sum of array elements: " + total);
		    }
		


		}

	


