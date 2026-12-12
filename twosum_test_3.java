package TWOPOINTERS;

public class twosum_test_3 {
		public static void main (String args [])
		{
			int arr[] = {0,1,0,3,12};
			
			int  i = 0;
			int n =arr.length;
			int j  =n-1;
			int target = 4 ;
			
			
			
			while ( i < n)
			{
			int sum = arr[i] + arr[j];
			
			if (sum == target)
			{
				
			}
			else if (sum < target)
			{
				i++;
				break;
			}
			else 
			{
				j--;
			}
			}
			System.out.println("Target Found At - " + i +" & "+ j + " Index  no.");
		}
		
		
}
