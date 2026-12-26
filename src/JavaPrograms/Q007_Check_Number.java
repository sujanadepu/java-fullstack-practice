package JavaPrograms;
//WAP to check whether the given number is Positive, Negative or Zero

import java.util.Scanner;

public class Q007_Check_Number {
		public static void main(String[] args) {
			Scanner s = new Scanner(System.in);
			System.out.println("Enter a Number");
			int n = s.nextInt();
			if (n > 0)
				System.out.println("Positive");
			else
				if (n < 0)
					System.out.println("Negative");
				else
					System.out.println("Zero");

		}

	

	}


