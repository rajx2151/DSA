package TWOPOINTERS;

import java.util.Arrays;

public class remove_duplication_test_3 {
		public static void main (String args []) {
			
			int arr[] = {1,1,1,2,2,2,5,5,5,6,6,6,8,8,8,8,9,9};
			
			int current = 0 ; //officer
			int next =1;  //cm
			int unique = 1;
			int n = arr.length;
			
			
			while (next < n)
			{
				if (arr[next-1] == arr[next])
				{
						next++;
						continue; 
				}
				
				else {
					current ++;
					arr[current] = arr[next];
					unique ++ ;
					next ++;
					
				}
			}
			
			System.out.println(Arrays.toString(Arrays.copyOf(arr,unique)));
		}
}
