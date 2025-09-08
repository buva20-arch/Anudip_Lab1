import java.util.Scanner;

class Bank {
    private double amount;

    // parameterized constructor
    public Bank(double amount) {
        this.amount = amount;
    }

    // withdraw method using ternary operator
    public void withdraw(double withdrawalAmount) {
        String message = (withdrawalAmount <= amount)
                ? "Withdrawal successful"
                : "Insufficient balance";

        System.out.println(message);

        // update balance only if sufficient
        amount = (withdrawalAmount <= amount) ? (amount - withdrawalAmount) : amount;
    }

    // deposit method
    public void deposit(double depositAmount) {
        amount += depositAmount;
        System.out.println("Deposit of " + depositAmount + " successful.");
    }

    // method to display balance
    public void displayBalance() {
        System.out.println("Total Balance: " + amount);
    }

    // main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Initialize with 10000
        Bank account = new Bank(10000);

        // Step 2: Take withdrawal input
        System.out.print("Enter withdrawal amount: ");
        double withdrawAmt = sc.nextDouble();
        account.withdraw(withdrawAmt);

        // Step 3: Take deposit input
        System.out.print("Enter deposit amount: ");
        double depositAmt = sc.nextDouble();
        account.deposit(depositAmt);

        // Step 4: Show final balance
        account.displayBalance();

        sc.close();
    }
}
