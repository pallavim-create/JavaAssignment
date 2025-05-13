package april28;

public class MinimumNumber {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {22,38,12,67,111,0};
        int min=arr[0];
        
        for(int i=1;i<arr.length;i++)
        if(arr[i]<min) {
        	min=arr[i];
        	
        }
        System.out.println("Maximum number from array Element is: "+min);
	}

}
