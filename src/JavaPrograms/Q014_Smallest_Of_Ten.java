package JavaPrograms;
//WAP to check whether the given char is vowel or consonant (switch)

import java.util.Scanner;

public class Q014_Smallest_Of_Ten {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        int num, smallest;

        System.out.print("Enter number 1: ");
        smallest = sc.nextInt(); // initialize with first number

        for (int i = 2; i <= 10; i++) {
            System.out.print("Enter number " + i + ": ");
            num = sc.nextInt();

            if (num < smallest) {
                smallest = num;
            }
        }

        System.out.println("Smallest number is: " + smallest);

        sc.close();
    }
	}

