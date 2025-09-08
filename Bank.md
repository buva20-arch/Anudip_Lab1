# Bank Class Program

-- question --  
Create a Bank class and declare an instance variable named `amount` of type double.

Create parameterized constructor to initialize variable `amount` with value **10000**.  
Create two methods `withdraw(double withdrawalAmount)` and `deposit(double depositAmount)`.

Calculate withdrawal based on some condition (using ternary operator):  
If amount is sufficient then **"Withdrawal successful"** message will be printed on the console and amount should be updated after withdrawal.  
Later on, deposit 5000 in the account balance.  
At the end display total balance on the console.  

Use constructor and ternary operator.  

**Sample input:**  
Amount = 10000  
Withdrawal amount = 5000  
Deposit amount = 5000  

---

-- code --
```java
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
```

---

-- output --  
**Sample Run (with input values 5000 and 5000):**

```
Enter withdrawal amount: 5000
Withdrawal successful
Enter deposit amount: 5000
Deposit of 5000.0 successful.
Total Balance: 10000.0
```
