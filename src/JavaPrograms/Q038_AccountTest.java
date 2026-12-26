/*
5. Create a class Customer with the fields custId, custName and custAddress.
Create a method display() which displays the Customer details.
Create a class Account with the fields acctId, acctType, Customer and acctBalance.
Create a method display() which displays Account Details.
Create a main class "AccountTest" to test the above classes.
Note: Use constructors to set the values to the fields of the classes.
*/
package JavaPrograms;

// Assignment 5: An account contains a Customer object.
public class Q038_AccountTest {
    static class Customer {
        int custId;
        String custName, custAddress;

        Customer(int custId, String custName, String custAddress) {
            this.custId = custId;
            this.custName = custName;
            this.custAddress = custAddress;
        }

        void display() {
            System.out.println("Customer ID = " + custId);
            System.out.println("Customer Name = " + custName);
            System.out.println("Customer Address = " + custAddress);
        }
    }

    static class Account {
        int acctId;
        String acctType;
        Customer customer;
        int acctBalance;

        Account(int acctId, String acctType, Customer customer, int acctBalance) {
            this.acctId = acctId;
            this.acctType = acctType;
            this.customer = customer;
            this.acctBalance = acctBalance;
        }

        void display() {
            System.out.println("Account ID = " + acctId);
            System.out.println("Account Type = " + acctType);
            customer.display();
            System.out.println("Account Balance = " + acctBalance);
        }
    }

    public static void main(String[] args) {
        Customer customer = new Customer(101, "Rakesh", "Hyderabad");
        Account account = new Account(12345, "Savings", customer, 5000);
        account.display();
    }
}

