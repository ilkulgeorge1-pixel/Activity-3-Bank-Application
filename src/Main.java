
public class Main {

    public static void main(String[] args) {

        // Creating first account using default constructor
        BankAccount account1 = new BankAccount();

        account1.setAccountHolder("George");
        account1.setAccountType("Savings");

        // Creating second account using parameterised constructor
        BankAccount account2 = new BankAccount(
            "1002", "John", "Current", 50000
        );

        // Accessing information using getters
        System.out.println("Account Holder: "
                + account1.getAccountHolder());

        System.out.println("Account Balance: "
                + account2.getBalance());

        // Depositing money
        account1.deposit(10000);
        account2.deposit(5000);

        // Withdrawing money
        account1.withdraw(2000);
        account2.withdraw(10000);

        // Testing invalid transactions
        account1.deposit(-500);
        account2.withdraw(100000);

        // Displaying account details
        System.out.println("\nFIRST ACCOUNT");
        account1.displayAccountDetails();

        System.out.println("\nSECOND ACCOUNT");
        account2.displayAccountDetails();
    }
}
