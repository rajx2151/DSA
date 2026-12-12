package TWOPOINTERS;


import java.util.*;
public class remove_duplicates_from_array {

	public static void main (String args[]) {
	int[] arr = {1, 1, 1, 2, 2, 2, 3, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 7, 7, 9, 9};
	
	int  n = arr.length;
	int cm  = 1;
	int officer = 0 ;
	int unique =1 ;
	
	while (cm < n)
	{
		if (arr[cm] == arr[cm-1])
		{
			cm++;
			continue ;
		}
		else 
		{
			officer++;
			arr[officer] = arr[cm];
			cm++;
			
			unique++;
			
		}
		
	}
	System.out.println(Arrays.toString(Arrays.copyOf(arr,unique)));
	
	
	
	
	}
}
