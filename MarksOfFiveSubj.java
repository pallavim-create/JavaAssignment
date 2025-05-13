package april28;

public class MarksOfFiveSubj {

	public static void main(String[] args) {
		
		       
		        int[] marks = {85, 72, 90, 66, 78};

		        int min = marks[0];
		        int max = marks[0];
		        int sum = 0;

		     
		        for (int mark : marks) {
		            if (mark < min) {
		                min = mark;
		            }
		            if (mark > max) {
		                max = mark;
		            }
		            sum += mark;
		        }

		        double average = sum / 5.0;

		      
		        System.out.println("Minimum Marks: " + min);
		        System.out.println("Maximum Marks: " + max);
		        System.out.println("Average Marks: " + average);
		    }
		

	}


