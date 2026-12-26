//to find area of a circle
package JavaPrograms;

import java.util.Scanner;

public class Q001_Circle {

	public static void main(String[] args)  {
		/*Scanner s = new Scanner(System.in);
		System.out.println("enter the radius:");
		double radius = s.nextDouble();
		double PI = 3.14;
		double area = PI * radius * radius;
		System.out.println("area of circle:"+ area);
		*/
		Scanner s = new Scanner(System.in);
		System.out.println("enter the radius:");
		double radius = s.nextDouble();
		System.out.println("enter thr PI:");
		double PI = s.nextDouble();
		double area = PI * radius * radius;
		System.out.println("area of circle:"+ area);
		s.close();   // Close the Scanner manually








	}

}
