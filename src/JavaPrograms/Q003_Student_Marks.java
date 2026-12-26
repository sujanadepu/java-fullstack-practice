package JavaPrograms;

/*WAP to accept roll number, name and marks in three subjects.
Find total and average. Display roll number, name, total and average*/
import java.util.Scanner;

public class Q003_Student_Marks {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter roll no:");
		int rollno=s.nextInt();
		System.out.println("enter name:");
		String name=s.next();
		System.out.println("enter marks in three subjects:");
		int mark1=s.nextInt();
		int mark2=s.nextInt();
		int mark3=s.nextInt();
		int totalmarks=mark1+mark2+mark3;
		int avg=(mark1+mark2+mark3)/3;
		System.out.println("enter rollnumber:"+rollno);
		System.out.println("enter name:"+name);
		System.out.println("enter totalmarks:"+totalmarks);
		System.out.println("enter average:"+avg);
		s.close();
		
		

	}

}
