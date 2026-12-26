
package JavaPrograms;
//1. WAP to check whether the given age is major (>=18) or minor
//Note: If the given age is <0 then display "Invalid Age"
import java.util.Scanner;

public class Q004_Major_Or_Minor {

	public static void main(String[] args) {
	Scanner s = new Scanner(System.in);
	System.out.println("enter the number:");
	int x = s.nextInt();
	if(x>=18) {
		System.out.println("major");}
	 else
	if(x<=0) {
	System.out.println("Invalid age");}
			else {
				System.out.println("minor");}
	
				
	
				
				

	}

}
