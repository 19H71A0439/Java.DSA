package basicccc;

import java.util.InputMismatchException;
import java.util.Scanner;

public class countthedigitsinanumber {
	static int countofnum(int num) {
		int n = Math.abs(num);
		int count = 0;
		if(n==0) {
			System.out.println("Enter greater number");
			return 1;
		}
		while(n>0) {
			count++;
			n=n/10;
		}
		return count;
	}

	public static void main(String[] args) {
		//n =12434
		Scanner sc = new Scanner(System.in);
		try {
		System.out.println("enter");
		int n = sc.nextInt();
		System.out.println(countofnum(n));
		}
		catch(InputMismatchException  e) {
			 throw new InputMismatchException("Invalid input! Only integers allowed.");
		}
		
		
		
	}

}
