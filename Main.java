public class Main {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("Alex", "1001", 500.00);
        BankAccount account2 = new BankAccount("Sam", "1002", 300.00);

        System.out.println("===== ONLINE BANKING APPLICATION =====");

        System.out.println("\n--- First account ---");
        account1.showInfo();

        System.out.println("\n--- Second account ---");
        account2.showInfo();

        System.out.println("\n--- Transactions ---");
        account1.deposit(150.00);
        account2.withdraw(50.00);
        account2.withdraw(500.00);

        System.out.println("\n--- Account comparison ---");
        if (account1.getBalance() > account2.getBalance()) {
            System.out.println(account1.getOwner() + " has more money.");}
        else if (account1.getBalance() < account2.getBalance()) {
            System.out.println(account2.getOwner() + " has more money.");}
        else {
            System.out.println("Both accounts have the same balance.");}

        System.out.println("\n--- Updated account information ---");
        account1.showInfo();
        System.out.println();
        account2.showInfo();

        System.out.println("\nThank you for using our application!");}}
