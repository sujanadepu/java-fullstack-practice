//WAP to check whether the given number is Even or Odd
package JavaPrograms;

import java.util.Scanner;

public class Q003A_Even_Or_Odd {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter a Number");
		int n = s.nextInt();
		if (n % 2 == 0)
			System.out.println("Even");
		else
			System.out.println("Odd");
		s.close();
	}

	}


