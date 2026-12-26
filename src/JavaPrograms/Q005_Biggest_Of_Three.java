package JavaPrograms;
//WAP to find biggest of given three numbers using conditional operator (?)
import java.util.Scanner;

public class Q005_Biggest_Of_Three {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter thr number:");
		int num1 = s.nextInt();
		System.out.println("enter the number:");
		int num2 = s.nextInt();
		System.out.println("enter the number:");
		int num3 = s.nextInt();
		int largest = (num1>num2)?(num1>num3?num1:num3):(num2>num3?num2:num3);
		System.out.println("largest of three numbers"+largest);
		

	}

}