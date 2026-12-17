public class BankAccount {
    private String owner;
    private String accountNumber;
    private double balance;

    public BankAccount(String owner, String accountNumber, double balance) {
        this.owner = owner;
        this.accountNumber = accountNumber;
        this.balance = balance;}

    public String getOwner() {
        return owner;
    }
    public void setOwner(String owner) {
        this.owner = owner;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;}}

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " deposited to " + owner + "'s account.");}
        else {
            System.out.println("Deposit amount must be positive."); }}

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");}
        else if (amount > balance) {
            System.out.println("Not enough money in " + owner + "'s account.");}
        else {
            balance -= amount;
            System.out.println(amount + " withdrawn from " + owner + "'s account."); }}

    public void showInfo() {
        System.out.println("Owner: " + owner);
        System.out.println("Account number: " + accountNumber);
        System.out.printf("Balance: $%.2f%n", balance); }}
