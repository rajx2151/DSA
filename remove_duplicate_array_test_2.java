package TWOPOINTERS;

import java.util.Arrays;

public class remove_duplicate_array_test_2 {
	public static void main (String args[])
	{
		int arr[] = {1,1,1,2,2,3,3,3,3,4,4,5,5,5,5,5,6,6,6};
		
		int i =1; //cm
		int j =0; //officer
		int k =1; //unique
		int n = arr.length;
		while(i < n) {
			
			if (arr[i] == arr[i-1])
			{
				i++;
				continue ;
			}
			else {
				j++;
				arr[j] =arr[i];
				i++;
				k++;
			}
		}
		System.out.println(Arrays.toString(Arrays.copyOf(arr,k)));
	}
}
