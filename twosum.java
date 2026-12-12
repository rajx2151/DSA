package TWOPOINTERS;

public class twosum {

	public static void main (String args[]) 
	{
	int[] arr = {1,2,3,4,5,6,7,8,9};
	int target = 10 ;
	
	for (int i =0 ; i< arr.length ;i++)
	{
		for (int j =0 ; j< arr.length ;j++) 
		{
			int sum = arr[i] + arr[j];
			if (sum ==target) {
				System.out.println( sum );
			}
			
			if (sum < target ) {
				i++;
			}
			else if (sum > target) {
				j-- ;
			}
			
		}
	}
		
	}
}
