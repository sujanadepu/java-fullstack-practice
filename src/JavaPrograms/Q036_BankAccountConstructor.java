/*
3. Convert the above two programs using constructors.

Account program: Create a class with attributes accountNo (int),
accountType (String) and accountBalance (int). Use a constructor to
initialize these attributes. Create withdraw() to subtract the given amount,
deposit() to add the given amount and dispAccountDetails() to display
accountNo, accountType and accountBalance.
Create a main class to test the functionality.
*/
package JavaPrograms;

// Initialize account details using a parameterized constructor.
class AccountConstructor {
    int accountNo;
    String accountType;
    int accountBalance;

    AccountConstructor(int accNo, String type, int balance) {
        this.accountNo = accNo;
        this.accountType = type;
        this.accountBalance = balance;
    }

    void withdraw(int amount) {
        if (amount <= accountBalance) {
            accountBalance -= amount;
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    void deposit(int amount) {
        accountBalance += amount;
    }

    void dispAccountDetails() {
        System.out.println("Account No = " + accountNo);
        System.out.println("Account Type = " + accountType);
        System.out.println("Balance = " + accountBalance);
    }
}

public class Q036_BankAccountConstructor {
    public static void main(String[] args) {
        AccountConstructor a1 = new AccountConstructor(12345, "Savings", 5000);
        a1.deposit(2000);
        a1.withdraw(1500);
        a1.dispAccountDetails();
    }
}

