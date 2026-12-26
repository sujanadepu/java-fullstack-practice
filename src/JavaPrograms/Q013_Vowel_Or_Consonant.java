package JavaPrograms;
//WAP to check whether the given char is vowel or consonant (switch)
import java.util.Scanner;

public class Q013_Vowel_Or_Consonant {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        // Convert to lowercase to handle both cases
        ch = Character.toLowerCase(ch);

        switch (ch) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("Vowel");
                break;

            default:
                if ((ch >= 'a' && ch <= 'z')) {
                    System.out.println("Consonant");
                } else {
                    System.out.println("Invalid character");
                }
        }

        sc.close();
    }


	}


