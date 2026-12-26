package JavaPrograms;

/*WAP to accept the current balance and display the following options/menu

1.Deposit
2.Withdraw
3.Display Balance
4.Exit

The menu should display repeatedly until the user chooses Exit*/
import java.util.Scanner;

public class Q016_Bank_Balance {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int bal,ch,amt;
		System.out.println("Enter Current Balance");
		bal = s.nextInt();
		do
		{
			System.out.println("1.Deposit");
			System.out.println("2.Withdraw");
			System.out.println("3.Display Balance");
			System.out.println("4.Exit");
			System.out.println("Enter your choice");
			ch = s.nextInt();
			switch (ch)
			{
				case 1: System.out.println("Enter amount to deposit"); 
				        amt = s.nextInt();
				        bal = bal + amt;
				        break;
				case 2: System.out.println("Enter amount to withdraw");
				 		amt = s.nextInt();
				 		if (amt > bal)
				 			System.out.println("Insuffient Balance");
				 		else
				 			bal = bal - amt;
				 		break;
				case 3: System.out.println("Current Balance = "+bal);break;
				case 4: System.out.println("Thank you for Banking");break;
				default: System.out.println("Invalid Choice");
			}
		}while (ch != 4);

	}



	}


