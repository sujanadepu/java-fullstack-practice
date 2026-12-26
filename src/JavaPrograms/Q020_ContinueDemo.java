package JavaPrograms;

/*WAP to display the following output

1 2 3 4 6 7 8 9 10*/

public class Q020_ContinueDemo {

	public static void main(String[] args) {
		int i=1;
		while (i <= 10)
		{
			if (i==5)
			{
				i++;
				continue;
			}
			System.out.print(i+" ");
			i++;
		}
	}


	}


