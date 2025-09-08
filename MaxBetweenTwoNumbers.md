# Maximum Between Two Numbers Program

-- question --  
Write a program to input two numbers and find the maximum between two numbers using the conditional/ternary operator.  

**Sample Input:**  
num1 = 10  
num2 = 30  

---

-- code --
```java
import java.util.Scanner;

public class MaxBetweenTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input two numbers
        System.out.print("Enter first number (num1): ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number (num2): ");
        int num2 = sc.nextInt();

        // Find maximum using ternary operator
        int max = (num1 > num2) ? num1 : num2;

        // Display result
        System.out.println("Maximum between " + num1 + " and " + num2 + " is: " + max);

        sc.close();
    }
}
```

---

-- output --  
**Sample Run (with input values 10 and 30):**  

```
Enter first number (num1): 10
Enter second number (num2): 30
Maximum between 10 and 30 is: 30
```
