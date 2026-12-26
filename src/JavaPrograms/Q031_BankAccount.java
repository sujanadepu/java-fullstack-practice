/*2. Create a class Account with the attributes accountNo – int, accountType – String,
accountBalance – int and methods setAccountDetails() which set the values to these
attributes, withdraw() which subtracts the given amount from the available balance,
deposit() which adds given amount to the available balance and dispAccountDetails()
which displays accountNo, accountType, accountBalance. Create a class Main1 which
contains main() method to test the functionality of Account class.*/

package JavaPrograms;


class Account {

    int accountNo;
    String accountType;
    int accountBalance;

    void setAccountDetails(int accNo, String type, int balance) {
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

public class Q031_BankAccount {
    public static void main(String[] args) {

        Account a1 = new Account();

        a1.setAccountDetails(12345, "Savings", 5000);

        a1.deposit(2000);
        a1.withdraw(1500);

        a1.dispAccountDetails();
    }
}
