package TWOPOINTERS;

import java.util.Arrays;

public class emove_duplicate_array_test_4 {
	public static void main(String args[]) {
		int arr[] = { 1, 1, 1, 2, 2, 2, 3, 3, 3, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 8, 8, 8, 9, 9, 9, };
		int i = 1;
		int j = 0;
		int k = 1;
		int n = arr.length;
		while (i < n) {
			if (arr[i] == arr[i - 1]) {
					i++;
					continue;
					
					
			}
			else
			{
				j++;
				
				arr[j]=arr[i];
				i++;
				k++;
			}
		}
		System.out.println(Arrays.toString(Arrays.copyOf(arr,k)));
	}
}
