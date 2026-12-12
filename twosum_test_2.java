package TWOPOINTERS;

public class twosum_test_2 {
	public static void main (String args[])
	{
		int arr[]= {2,7,11,15};
		int high =arr.length -1;
		int low = 0;
		int target =9;
	
		while(low < high)
		{
		int	sum = arr[low] + arr[high];
			if (sum == target)
			{
				 System.out.println("Target Found !!" + "Low -- "+low + "   High -- "+high ); 
				 break;
			}
			if (sum < target)
			{
				low ++;
			}
			else
			{
				high --;
			}
		}
		
	}
}
