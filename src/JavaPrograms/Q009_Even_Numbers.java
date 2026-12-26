package JavaPrograms;
//WAP to display even numbers from 1 to 100
public class Q009_Even_Numbers {

	public static void main(String[] args) {
		int i=1;
		while (i <= 100)
		{
			if (i % 2 == 0)
				System.out.println(i+" ");
			i++;
		}

	}

}
