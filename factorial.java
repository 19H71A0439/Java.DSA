package basic;

import java.util.Scanner;

public class factorial {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter factorial number");
		int n = sc.nextInt();
		int fact=1;
		/*
		 * while(n>=1) { fact = fact * n; n--;
		 * 
		 * }
		 */
		for(int i=1;i<=n;i++) {
			fact *= i;
		}
		System.out.println("Factorial of the given number is "+fact);
		int noofzeros =0;
		while(n>0) {
			n=n/5;
			
			
			
		}
		System.out.println("noofzeros"+noofzeros);
	}

}
