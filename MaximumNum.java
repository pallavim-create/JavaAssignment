package april28;

public class MaximumNum {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {22,38,12,67,111,0};
        int max=arr[0];
        
        for(int i=1;i<arr.length;i++)
        if(arr[i]>max) {
        	max=arr[i];
        	
        }
        System.out.println("Maximum number from array Element is: "+max);
	}

}
