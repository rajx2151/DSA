package BASICS;
import java.util.Scanner;
import java.util.*;
public class ADDITION {

	void addition (int a , int b) {
	
		int sum = a + b ;
		System.out.println("Sum = "+ a + "  "+b + " + " + sum);
	
	}
	
	public static void main (String raj[]) {
		
		int a ;
		int b ;
		Scanner sc =new Scanner (System.in);
			
			System.out.println("Enter first Number :" );
			a =sc.nextInt();
			System.out.println("Enter Swecond Number : ");
			b =sc.nextInt();
		ADDITION obj=new ADDITION();
		obj.addition(a, b);
		
			
		
	}
}
