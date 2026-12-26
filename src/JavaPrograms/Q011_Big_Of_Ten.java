package JavaPrograms;
//WAP to find biggest of given 10 numbers
import java.util.Scanner;

public class Q011_Big_Of_Ten {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int n,i=1,big=0;
		while (i <= 10)
		{
			System.out.println("Enter a Number");
			n = s.nextInt();
			if (n > big)
				big = n;
			i++;
		}
		System.out.println("Big = "+big);
	}

	}


