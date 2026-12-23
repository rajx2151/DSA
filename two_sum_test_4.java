package TWOPOINTERS;

public class two_sum_test_4 {

	
	public static void main (String args[])
	{
		int arr[]= {1,2,3,4,5,6,7,8,9};
		
		int i = 0 ;
		int j =arr.length-1;
		int n =arr.length;
		int target =11;
		while (i < n)
		{
		int	sum = arr[i] + arr[j];
		
		if (sum == target)
		{
			System.out.println("Target Found at " + i + " & "+j);
			break;
		}
		else if (sum < target)
		{
			i++;
		}
		else if( sum > target)
		{
			j--;
		}
		}
	}
}
