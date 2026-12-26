package JavaPrograms;

/*WAP to accept two numbers and display the following options/menu

1.Add
2.Subtract
3.Multiply
4.Divide

Display result based on the user choice

Ex:
	n1=10, n2=5, ch=1 => Result = 15
	n1=10, n2=5, ch=3 => Result = 50
	n1=10, n2=5, ch=8 => Invalid Choice*/
import java.util.Scanner;

public class Q008_Calculator {

		public static void main(String[] args) {
			Scanner s = new Scanner(System.in);
			int res = 0;
			System.out.println("Enter two numbers");
			int n1 = s.nextInt();
			int n2 = s.nextInt();
			System.out.println("1.Add");
			System.out.println("2.Subtract");
			System.out.println("3.Multiply");
			System.out.println("4.Divide");
			System.out.println("Enter your choice");
			int ch = s.nextInt();
			switch (ch)
			{
				case 1: res = n1 + n2;break;
				case 2: res = n1 - n2;break;
				case 3: res = n1 * n2;break;
				case 4: res = n1 / n2;break;
				default: System.out.println("Invalid Choice");System.exit(1);//comes out of program
			}
			System.out.println("Result = "+res);
		}

	}