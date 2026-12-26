package JavaPrograms;
//WAP to find sum of even numbers and sum of odd numbers from 1 to 100
//int sumEven=0, sumOdd=0;

public class Q012_Sum_Of_Even_Odd {

	public static void main(String[] args) {
		int sumEven=0,sumodd=0;
		int i=1;
		while(i<=100) {
			if(i%2==0) {
				sumEven+=i;
			}
			else {
				sumodd+=i;
			}
			i++;
		}
		System.out.println("sum of even numbers: "+sumEven);
		System.out.println("sum of odd numbers: "+sumodd);
		

	}

	}


