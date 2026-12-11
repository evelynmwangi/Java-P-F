
public class Main {

    public static void main(String[] args) {

        // Creating two customers and their bank accounts
        BankAccount account1 = new BankAccount(
            "ACC-1025", "Evelyn Mwangi", "Savings", 15000
        );

        BankAccount account2 = new BankAccount(
            "ACC-2048", "Daniel Mwangi", "Current", 25000
        );


        // Displaying the initial account information
        System.out.println("===== WELCOME TO OUR BANK =====");

        System.out.println("\nFIRST CUSTOMER");
        account1.displayAccountDetails();

        System.out.println("\nSECOND CUSTOMER");
        account2.displayAccountDetails();


        // Retrieving information using a getter
        System.out.println("\nCustomer name: "
                + account1.getAccountHolder());


        // Updating the customer's account holder name
        account1.setAccountHolder("Evelyn M. Mwangi");


        // Making a deposit
        System.out.println("\n===== DEPOSIT TRANSACTION =====");

        if (account1.deposit(5000)) {
            System.out.println("Your deposit has been completed successfully.");
        } else {
            System.out.println("Deposit unsuccessful. Check the amount.");
        }


        // Making a withdrawal
        System.out.println("\n===== WITHDRAWAL TRANSACTION =====");

        if (account1.withdraw(2000)) {
            System.out.println("Your withdrawal was successful.");
        } else {
            System.out.println("Withdrawal declined. Check your balance.");
        }


        // Checking how the system handles invalid transactions
        System.out.println("\n===== TRANSACTION VALIDATION =====");

        if (!account1.deposit(-1000)) {
            System.out.println("Invalid deposit rejected.");
        }

        if (!account1.withdraw(50000)) {
            System.out.println("Insufficient funds. Transaction declined.");
        }


        // Showing the updated account information
        System.out.println("\n===== UPDATED ACCOUNT INFORMATION =====");
        account1.displayAccountDetails();

        System.out.println("\nThank you for banking with us!");

    }
}
