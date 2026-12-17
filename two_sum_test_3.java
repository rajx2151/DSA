package TWOPOINTERS;

public class two_sum_test_3 {
		public static void main (String args[])
		{
			int arr[]= {1,3,9,10,13};
			
			int target =13;
			int i =0;
			int j =arr.length-1;
			
			
			while (i < arr.length)
			{
			int	sum = arr[i] + arr[j];
				if ( sum == target )
				{
					System.out.println("Target Found at " + i + " & "+j);
					break ;
					
				}
				else if (sum < target )
				{
					i++;
				}
				else 
				{
					j--;
				}
				
			}

}
}
