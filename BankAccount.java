
public class BankAccount {

    // Information belonging to each customer's account
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;


    // Constructor used when no account information is provided
    public BankAccount() {
        accountNumber = "ACC-0001";
        accountHolder = "New Customer";
        accountType = "Savings";
        balance = 0.00;
    }


    // Constructor that allows the user to provide account information
    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double balance) {

        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);

        if (balance < 0) {
            throw new IllegalArgumentException(
                "Starting balance cannot be below zero.");
        }

        this.balance = balance;
    }


    // Methods for retrieving customer account information
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }


    // Methods for updating account information safely
    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Please provide a valid account number.");
        }
        this.accountNumber = accountNumber;
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Customer name cannot be left blank.");
        }
        this.accountHolder = accountHolder;
    }

    public void setAccountType(String accountType) {
        if (accountType == null ||
            (!accountType.equalsIgnoreCase("Savings") &&
             !accountType.equalsIgnoreCase("Current"))) {
            throw new IllegalArgumentException(
                "Choose either Savings or Current account.");
        }
        this.accountType = accountType;
    }


    // Adds money to the customer's available balance
    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }

        balance = balance + amount;
        return true;
    }


    // Deducts money after checking the available balance
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }

        balance = balance - amount;
        return true;
    }


    // Prints a summary of the customer's bank account
    public void displayAccountDetails() {
        System.out.println("\n----- CUSTOMER ACCOUNT SUMMARY -----");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.printf("Available Funds: KSh %.2f%n", balance);
        System.out.println("------------------------------------");
    }

}
