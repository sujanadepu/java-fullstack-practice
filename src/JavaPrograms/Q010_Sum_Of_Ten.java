package JavaPrograms;
//WAP to find sum of given 10 numbers
import java.util.Scanner;

public class Q010_Sum_Of_Ten {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int n,i=1,sum=0;
		while (i <= 10)
		{
			System.out.println("Enter a Number");
			n = s.nextInt();
			sum = sum + n;//sum += n; 
			i++;
		}
		System.out.println("Sum = "+sum);
	}

	}

